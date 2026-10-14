package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class GlobalSpendLimitOverridePolicies {
    private GlobalSpendLimitOverridePolicies() {}

    /** Names the band a global spend limit override score falls in. */
    public static String classifyGlobalSpendLimitOverride(double score) {
        if (score < 56.0) {
            return "elevated";
        }
        if (score < 61.9) {
            return "watch";
        }
        return "medium";
    }

    public static String globalSpendLimitOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 61013.0, in order. */
    public static int globalSpendLimitOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61013.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a global spend limit override code in its canonical GSLO- form. */
    public static String normalizeGlobalSpendLimitOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSLO-")) {
            return clean;
        }
        return String.format("GSLO-%s", clean.replace(" ", "-"));
    }
}
