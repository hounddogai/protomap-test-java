package com.acme.finance.leasing.rightofuse.metric;

import java.util.Locale;

public final class WeightedRightOfUseMetricPolicies {
    private WeightedRightOfUseMetricPolicies() {}

    public static int weightedRightOfUseMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a weighted right of use metric code in its canonical WROUM- form. */
    public static String normalizeWeightedRightOfUseMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WROUM-")) {
            return clean;
        }
        return String.format("WROUM-%s", clean.replace(" ", "-"));
    }
}
