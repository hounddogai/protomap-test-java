package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalJournalLedgerPolicies {
    private RegionalJournalLedgerPolicies() {}

    public static List<String> mergeRegionalJournalLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a regional journal ledger code in its canonical RJL- form. */
    public static String normalizeRegionalJournalLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RJL-")) {
            return clean;
        }
        return String.format("RJL-%s", clean.replace(" ", "-"));
    }
}
