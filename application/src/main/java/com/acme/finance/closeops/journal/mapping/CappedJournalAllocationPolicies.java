package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedJournalAllocationPolicies {
    private CappedJournalAllocationPolicies() {}

    public static List<String> mergeCappedJournalAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int cappedJournalAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a capped journal allocation code in its canonical CJA- form. */
    public static String normalizeCappedJournalAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CJA-")) {
            return clean;
        }
        return String.format("CJA-%s", clean.replace(" ", "-"));
    }
}
