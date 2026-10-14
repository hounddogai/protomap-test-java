package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalAgreementPolicies {
    private JournalAgreementPolicies() {}

    /** Puts a journal agreement code in its canonical JA- form. */
    public static String normalizeJournalAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JA-")) {
            return clean;
        }
        return String.format("JA-%s", clean.replace(" ", "-"));
    }

    public static int journalAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static List<String> mergeJournalAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
