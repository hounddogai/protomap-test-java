package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class WeightedFilingSnapshotPolicies {
    private WeightedFilingSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 57419.0, in order. */
    public static int weightedFilingSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57419.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double weightedFilingSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a weighted filing snapshot code in its canonical WFS- form. */
    public static String normalizeWeightedFilingSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WFS-")) {
            return clean;
        }
        return String.format("WFS-%s", clean.replace(" ", "-"));
    }
}
