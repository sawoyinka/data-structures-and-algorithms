package autocomplete;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Ternary search tree (TST) implementation of the {@link Autocomplete} interface.
 *
 * @see Autocomplete
 */
public class TernarySearchTreeAutocomplete implements Autocomplete {
    /**
     * The overall root of the tree: the first character of the first autocompletion term added to this tree.
     */
    private Node overallRoot;

    /**
     * Constructs an empty instance.
     */
    public TernarySearchTreeAutocomplete() {
        overallRoot = null;
    }

    @Override
    public void addAll(Collection<? extends CharSequence> terms) {
        for (CharSequence term: terms) {
            overallRoot = addTerm(overallRoot, term, 0);
        }
    }
    private Node addTerm(Node curr, CharSequence term, int index) {
        if (index >= term.length()) {
            return curr;
        }

        char c = term.charAt(index);

        if (curr == null) {
            curr = new Node(c);
            //curr.mid = addTerm(curr.mid, term, index + 1);
        }

        if (c < curr.data) {
            curr.left = addTerm(curr.left, term, index);
        }
        else if (c > curr.data) {
            curr.right = addTerm(curr.right, term, index);
        }
        else if (index < term.length() - 1) {
            curr.mid = addTerm(curr.mid, term, index + 1);
        }
        else if (index == term.length() - 1) {
            //curr = new Node(c);
            curr.isTerm = true;
        }

        return curr;
    }

    @Override
    public List<CharSequence> allMatches(CharSequence prefix) {
        List<CharSequence> matches = new ArrayList<CharSequence>();
        if (prefix == null || prefix.isEmpty()) {
            return matches;
        }
        findMatches(overallRoot, prefix, "", matches);
        return matches;
    }

    private void findMatches(Node curr, CharSequence prefix,
                                     CharSequence soFar, List<CharSequence> matches) {
        if (curr == null) {
            return;
        }

        if (prefix.isEmpty()) {
            getRemainingChars(curr.mid, soFar + Character.toString(curr.data), matches);
            return;
        }

        char c = prefix.charAt(0);
        if (c < curr.data) {
            findMatches(curr.left, prefix, soFar, matches);
        }
        else if (c > curr.data) {
            findMatches(curr.right, prefix, soFar, matches);
        }
        else {
            findMatches(curr.mid, prefix.subSequence(1, prefix.length()), soFar + Character.toString(curr.data), matches);
            getRemainingChars(curr.left, soFar, matches);
            getRemainingChars(curr.right, soFar, matches);
        }
    }

    private void getRemainingChars(Node node, CharSequence soFar, List<CharSequence> matches) {
        if (node == null) {
            return;
        }

        getRemainingChars(node.left, soFar, matches);

        if (node.isTerm) {
            matches.add(soFar + Character.toString(node.data));
        }

        getRemainingChars(node.mid, soFar + Character.toString(node.data), matches);
        getRemainingChars(node.right, soFar, matches);
    }


    /**
     * A search tree node representing a single character in an autocompletion term.
     */
    private static class Node {
        private final char data;
        private boolean isTerm;
        private Node left;
        private Node mid;
        private Node right;

        public Node(char data) {
            this.data = data;
            this.isTerm = false;
            this.left = null;
            this.mid = null;
            this.right = null;
        }
    }
}
