package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyNavProposalPolicies {
    private LegacyNavProposalPolicies() {}

    public static int legacyNavProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a legacy nav proposal code in its canonical LNP- form. */
    public static String normalizeLegacyNavProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LNP-")) {
            return clean;
        }
        return String.format("LNP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacyNavProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
