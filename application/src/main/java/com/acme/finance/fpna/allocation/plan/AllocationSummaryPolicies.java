package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationSummaryPolicies {
    private AllocationSummaryPolicies() {}

    public static List<String> mergeAllocationSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a allocation summary score falls in. */
    public static String classifyAllocationSummary(double score) {
        if (score < 5.0) {
            return "ok";
        }
        if (score < 28.4) {
            return "medium";
        }
        if (score < 75.1) {
            return "critical";
        }
        if (score < 77.7) {
            return "low";
        }
        return "elevated";
    }

    /** Puts a allocation summary code in its canonical AS- form. */
    public static String normalizeAllocationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AS-")) {
            return clean;
        }
        return String.format("AS-%s", clean.replace(" ", "-"));
    }
}
