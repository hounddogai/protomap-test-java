package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RollingPeriodCloseSnapshotPolicies {
    private RollingPeriodCloseSnapshotPolicies() {}

    public static String rollingPeriodCloseSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a rolling period close snapshot code in its canonical RPCS- form. */
    public static String normalizeRollingPeriodCloseSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPCS-")) {
            return clean;
        }
        return String.format("RPCS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 33671.0, in order. */
    public static int rollingPeriodCloseSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33671.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double rollingPeriodCloseSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
