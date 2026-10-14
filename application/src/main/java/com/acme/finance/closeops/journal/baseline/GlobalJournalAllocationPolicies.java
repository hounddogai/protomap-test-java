package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalJournalAllocationPolicies {
    private GlobalJournalAllocationPolicies() {}

    public static List<String> mergeGlobalJournalAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global journal allocation code in its canonical GJA- form. */
    public static String normalizeGlobalJournalAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GJA-")) {
            return clean;
        }
        return String.format("GJA-%s", clean.replace(" ", "-"));
    }
}
