package com.acme.finance.leasing.amortization.rule;

import java.util.List;
import java.util.Locale;

public final class TieredAmortizationSnapshotPolicies {
    private TieredAmortizationSnapshotPolicies() {}

    /** Names the band a tiered amortization snapshot score falls in. */
    public static String classifyTieredAmortizationSnapshot(double score) {
        if (score < 69.5) {
            return "minimal";
        }
        if (score < 93.5) {
            return "medium";
        }
        return "elevated";
    }

    /** Puts a tiered amortization snapshot code in its canonical TAS- form. */
    public static String normalizeTieredAmortizationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAS-")) {
            return clean;
        }
        return String.format("TAS-%s", clean.replace(" ", "-"));
    }

    public static int tieredAmortizationSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 84027.0, in order. */
    public static int tieredAmortizationSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84027.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
