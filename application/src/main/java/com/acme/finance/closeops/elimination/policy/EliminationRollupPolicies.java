package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class EliminationRollupPolicies {
    private EliminationRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 80579.0, in order. */
    public static int eliminationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80579.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String eliminationRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double eliminationRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a elimination rollup code in its canonical ER- form. */
    public static String normalizeEliminationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ER-")) {
            return clean;
        }
        return String.format("ER-%s", clean.replace(" ", "-"));
    }
}
