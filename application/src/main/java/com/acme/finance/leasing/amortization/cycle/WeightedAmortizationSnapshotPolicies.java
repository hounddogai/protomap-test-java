package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedAmortizationSnapshotPolicies {
    private WeightedAmortizationSnapshotPolicies() {}

    /** Puts a weighted amortization snapshot code in its canonical WAS- form. */
    public static String normalizeWeightedAmortizationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WAS-")) {
            return clean;
        }
        return String.format("WAS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a weighted amortization snapshot score falls in. */
    public static String classifyWeightedAmortizationSnapshot(double score) {
        if (score < 20.4) {
            return "minimal";
        }
        if (score < 76.8) {
            return "high";
        }
        if (score < 77.7) {
            return "low";
        }
        if (score < 93.5) {
            return "critical";
        }
        return "watch";
    }

    public static double weightedAmortizationSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int weightedAmortizationSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
