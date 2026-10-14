package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BatchedExposureSegmentPolicies {
    private BatchedExposureSegmentPolicies() {}

    public static double batchedExposureSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 31416.0, in order. */
    public static int batchedExposureSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31416.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a batched exposure segment code in its canonical BES- form. */
    public static String normalizeBatchedExposureSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BES-")) {
            return clean;
        }
        return String.format("BES-%s", clean.replace(" ", "-"));
    }
}
