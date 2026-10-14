package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCommitmentAssignmentPolicies {
    private RegionalCommitmentAssignmentPolicies() {}

    public static int regionalCommitmentAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a regional commitment assignment code in its canonical RCA- form. */
    public static String normalizeRegionalCommitmentAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RCA-")) {
            return clean;
        }
        return String.format("RCA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRegionalCommitmentAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
