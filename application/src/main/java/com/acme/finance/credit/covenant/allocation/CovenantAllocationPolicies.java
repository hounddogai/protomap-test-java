package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantAllocationPolicies {
    private CovenantAllocationPolicies() {}

    public static List<String> mergeCovenantAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int covenantAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a covenant allocation score falls in. */
    public static String classifyCovenantAllocation(double score) {
        if (score < 42.1) {
            return "low";
        }
        if (score < 82.0) {
            return "medium";
        }
        if (score < 82.4) {
            return "watch";
        }
        if (score < 94.8) {
            return "critical";
        }
        return "minimal";
    }

    /** Puts a covenant allocation code in its canonical CA- form. */
    public static String normalizeCovenantAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }
}
