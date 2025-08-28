package braille;

import java.util.ArrayList;

/**
 * Contains methods to translate Braille to English and English to Braille using
 * a BST.
 * Reads encodings, adds characters, and traverses tree to find encodings.
 * 
 * @author Seth Kelley
 * @author Kal Pandit
 */
public class BrailleTranslator {

    private TreeNode treeRoot;

    /**
     * Default constructor, sets symbols to an empty ArrayList
     */
    public BrailleTranslator() {
        treeRoot = null;
    }

    /**
     * Reads encodings from an input file as follows:
     * - One line has the number of characters
     * - n lines with character (as char) and encoding (as string) space-separated
     * USE StdIn.readChar() to read character and StdIn.readLine() after reading
     * encoding
     * 
     * @param inputFile the input file name
     */
    public void createSymbolTree(String inputFile) {

        /* PROVIDED, DO NOT EDIT */

        StdIn.setFile(inputFile);
        int numberOfChars = Integer.parseInt(StdIn.readLine());
        for (int i = 0; i < numberOfChars; i++) {
            Symbol s = readSingleEncoding();
            addCharacter(s);
        }
    }

    /**
     * Reads one line from an input file and returns its corresponding
     * Symbol object
     * 
     * ONE line has a character and its encoding (space separated)
     * 
     * @return the symbol object
     */
    public Symbol readSingleEncoding() {
        // WRITE YOUR CODE HERE
        char character = StdIn.readChar();
        String encoding = StdIn.readString();
        StdIn.readLine();
        Symbol symbol = new Symbol(character, encoding);
        


        return symbol; // Replace this line, it is provided so your code compiles
    }

    /**
     * Adds a character into the BST rooted at treeRoot.
     * Traces encoding path (0 = left, 1 = right), starting with an empty root.
     * Last digit of encoding indicates position (left or right) of character within
     * parent.
     * 
     * @param newSymbol the new symbol object to add
     */

     
    public void addCharacter(Symbol newSymbol) {
        // WRITE YOUR CODE HERE
        String encoding = newSymbol.getEncoding();
        if(treeRoot == null){
            treeRoot = new TreeNode(new Symbol(""), null, null);
        }
        TreeNode currNode = treeRoot;
        for(int i = 0; i < encoding.length(); i++) {
            Symbol dirSymbol = new Symbol();
            String partialEncoding = encoding.substring(0, i+1);
            if(i == encoding.length() - 1){
                dirSymbol = new Symbol(newSymbol.getCharacter(),partialEncoding);
                         }
            else{
                dirSymbol = new Symbol(partialEncoding);
            }
            TreeNode nextNode = new TreeNode(dirSymbol, null, null);
            if(encoding.charAt(i) == 'R'){
                if(currNode.getRight() == null){
                    currNode.setRight(nextNode);
                }
                currNode = currNode.getRight();
            }
            
            if(encoding.charAt(i) == 'L'){
                if(currNode.getLeft() == null){
                    currNode.setLeft(nextNode);
                }
                currNode = currNode.getLeft();
            }
  
    }
}

    /**
     * Given a sequence of characters, traverse the tree based on the characters
     * to find the TreeNode it leads to
     * 
     * @param encoding Sequence of braille (Ls and Rs)
     * @return Returns the TreeNode of where the characters lead to, or null if there is no path
     */
    public TreeNode getSymbolNode(String encoding) {
        // WRITE YOUR CODE HERE
       
        TreeNode currNode = treeRoot;
        for(int i = 0; i < encoding.length(); i++){
            if(encoding.charAt(i) == 'R'){
                if(currNode.getRight()!= null){
                    currNode = currNode.getRight();
                }
            }
            if(encoding.charAt(i) == 'L'){
                if(currNode.getLeft()!= null){
                    currNode = currNode.getLeft();
                }
            }
           
        }

        return currNode; // Replace this line, it is provided so your code compiles
    }

    /**
     * Given a character to look for in the tree will return the encoding of the
     * character
     * 
     * @param character The character that is to be looked for in the tree
     * @return Returns the String encoding of the character
     */
    private String findPath(TreeNode currNode, char character){
        Symbol dirSymbol = currNode.getSymbol();
        String answer = null;
        if(dirSymbol.getCharacter() != character){
            if(currNode.getLeft() != null){
                answer = findPath(currNode.getLeft(), character);
               if(answer != null){
                return answer;
               }
            }
            if(currNode.getRight() != null){
               answer = findPath(currNode.getRight(), character);
               if(answer != null){
                return answer;
               }
            }
        }
        else{
            answer = dirSymbol.getEncoding();
        }
        return answer;
    }
    public String findBrailleEncoding(char character) {
        // WRITE YOUR CODE HERE
        return findPath(treeRoot, character);
        
    // Replace this line, it is provided so your code compiles
    }

    /**
     * Given a prefix to a Braille encoding, return an ArrayList of all encodings that start with
     * that prefix
     * 
     * @param start the prefix to search for
     * @return all Symbol nodes which have encodings starting with the given prefix
     */
    private void preOrder(TreeNode currNode, ArrayList<Symbol> encodingList) {
        if(currNode == null){
            return;
        }
        Symbol dirSymbol = currNode.getSymbol();
        preOrder(currNode.getRight(), encodingList);
        preOrder(currNode.getLeft(), encodingList);
        if(dirSymbol.getCharacter() != Character.MIN_VALUE && dirSymbol != null) {
                encodingList.add(currNode.getSymbol());
            }
        }
    
    public ArrayList<Symbol> encodingsStartWith(String start) {
        // WRITE YOUR CODE HERE

        TreeNode startNode = getSymbolNode(start);
        ArrayList<Symbol> encodingList = new ArrayList<>();
        preOrder(startNode, encodingList);
        int length = encodingList.size()-1;
        ArrayList<Symbol> startList = new ArrayList<>(length);
        for(int i = 0; i <= length; i++){
            startList.add(encodingList.get(length-i));
        }
        return startList;
 // Replace this line, it is provided so your code compiles
    }

    /**
     * Reads an input file and processes encodings six chars at a time.
     * Then, calls getSymbolNode on each six char chunk to get the
     * character.
     * 
     * Return the result of all translations, as a String.
     * @param input the input file
     * @return the translated output of the Braille input
     */

    public String translateBraille(String input) {
        // WRITE YOUR CODE HERE
        StdIn.setFile(input);
        String code = StdIn.readString();
        
        String encode = null;
        String answer = null;
        for(int i = 0; i < code.length(); i += 6){
            encode = code.substring(i,i+6);
            if(answer == null){
                answer = Character.toString(getSymbolNode(encode).getSymbol().getCharacter());
            }
            else{
            answer = answer + getSymbolNode(encode).getSymbol().getCharacter();
            }
            
        }

        return answer;

 // Replace this line, it is provided so your code compiles
    }


    /**
     * Given a character, delete it from the tree and delete any encodings not
     * attached to a character (ie. no children).
     * 
     * @param symbol the symbol to delete
     */
    public void deleteSymbol(char symbol) {
        // WRITE YOUR CODE HERE
        String encode = findBrailleEncoding(symbol);
        for(int i = encode.length(); i > 0; i--) {
            if(encode.substring(i-1,i) == "L") {

                getSymbolNode(encode.substring(0,i-1)).setLeft(null);
            }
            if((encode.substring(i-1,i) == "R")) {

                getSymbolNode(encode.substring(0,i-1)).setRight(null);
            }
            
            if(getSymbolNode(encode.substring(0,i-1)).getRight() != null || getSymbolNode(encode.substring(0,i-1)).getLeft() != null){
                if(i == 1){
                treeRoot = null;
            }
                break;
            }
           

        }
    }

    public TreeNode getTreeRoot() {
        return this.treeRoot;
    }

    public void setTreeRoot(TreeNode treeRoot) {
        this.treeRoot = treeRoot;
    }

    public void printTree() {
        printTree(treeRoot, "", false, true);
    }

    private void printTree(TreeNode n, String indent, boolean isRight, boolean isRoot) {
        StdOut.print(indent);

        // Print out either a right connection or a left connection
        if (!isRoot)
            StdOut.print(isRight ? "|+R- " : "--L- ");

        // If we're at the root, we don't want a 1 or 0
        else
            StdOut.print("+--- ");

        if (n == null) {
            StdOut.println("null");
            return;
        }
        // If we have an associated character print it too
        if (n.getSymbol() != null && n.getSymbol().hasCharacter()) {
            StdOut.print(n.getSymbol().getCharacter() + " -> ");
            StdOut.print(n.getSymbol().getEncoding());
        }
        else if (n.getSymbol() != null) {
            StdOut.print(n.getSymbol().getEncoding() + " ");
            if (n.getSymbol().getEncoding().equals("")) {
                StdOut.print("\"\" ");
            }
        }
        StdOut.println();

        // If no more children we're done
        if (n.getSymbol() != null && n.getLeft() == null && n.getRight() == null)
            return;

        // Add to the indent based on whether we're branching left or right
        indent += isRight ? "|    " : "     ";

        printTree(n.getRight(), indent, true, false);
        printTree(n.getLeft(), indent, false, false);
    }

}
