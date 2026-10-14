package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedPoolSlotPolicies {
    private BatchedPoolSlotPolicies() {}

    /** Puts a batched pool slot code in its canonical BPS- form. */
    public static String normalizeBatchedPoolSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPS-")) {
            return clean;
        }
        return String.format("BPS-%s", clean.replace(" ", "-"));
    }

    public static double batchedPoolSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String batchedPoolSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
