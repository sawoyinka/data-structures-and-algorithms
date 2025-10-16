package autocomplete;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import java.util.Collections;

/**
 * Binary search implementation of the {@link Autocomplete} interface.
 *
 * @see Autocomplete
 */
public class BinarySearchAutocomplete implements Autocomplete {
    /**
     * {@link List} of added autocompletion terms.
     */
    private final List<CharSequence> elements;

    /**
     * Constructs an empty instance.
     */
    public BinarySearchAutocomplete() {
        elements = new ArrayList<>();
    }

    @Override
    public void addAll(Collection<? extends CharSequence> terms) {
        Iterator<? extends CharSequence> iterator =  terms.iterator();
        while (iterator.hasNext()) {
            elements.add(iterator.next());
        }

        Collections.sort(elements, CharSequence::compare);
    }

    @Override
    public List<CharSequence> allMatches(CharSequence prefix) {
        List<CharSequence> matches = new ArrayList<CharSequence>();

        int start = Collections.binarySearch(elements, prefix, CharSequence::compare);
        int i = start;
        if (start < 0) {
            i = -(i + 1);
        }

        while (conditions(elements.get(i), prefix)) {
            matches.add(elements.get(i));
            i++;
        }
        return matches;
    }

    private boolean conditions(CharSequence element, CharSequence prefix) {
        if (prefix.length() > element.length()) {
            return false;
        }
        if (!element.subSequence(0, prefix.length()).equals(prefix)){
            return false;
        }
        return true;
    }
}
