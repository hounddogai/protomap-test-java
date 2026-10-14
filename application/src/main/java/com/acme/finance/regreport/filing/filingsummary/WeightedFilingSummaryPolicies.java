package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedFilingSummaryPolicies {
    private WeightedFilingSummaryPolicies() {}

    /** Puts a weighted filing summary code in its canonical WFS- form. */
    public static String normalizeWeightedFilingSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WFS-")) {
            return clean;
        }
        return String.format("WFS-%s", clean.replace(" ", "-"));
    }

    public static String weightedFilingSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
