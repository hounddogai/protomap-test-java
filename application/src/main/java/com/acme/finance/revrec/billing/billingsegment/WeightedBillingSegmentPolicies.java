package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedBillingSegmentPolicies {
    private WeightedBillingSegmentPolicies() {}

    /** Puts a weighted billing segment code in its canonical WBS- form. */
    public static String normalizeWeightedBillingSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WBS-")) {
            return clean;
        }
        return String.format("WBS-%s", clean.replace(" ", "-"));
    }

    public static String weightedBillingSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
