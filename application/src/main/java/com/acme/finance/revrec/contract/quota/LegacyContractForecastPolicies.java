package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyContractForecastPolicies {
    private LegacyContractForecastPolicies() {}

    public static double legacyContractForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.57;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 14404.0, in order. */
    public static int legacyContractForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14404.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String legacyContractForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a legacy contract forecast code in its canonical LCF- form. */
    public static String normalizeLegacyContractForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCF-")) {
            return clean;
        }
        return String.format("LCF-%s", clean.replace(" ", "-"));
    }
}
