package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class GlobalScenarioVariancePolicies {
    private GlobalScenarioVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 33477.0, in order. */
    public static int globalScenarioVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33477.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double globalScenarioVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a global scenario variance code in its canonical GSV- form. */
    public static String normalizeGlobalScenarioVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSV-")) {
            return clean;
        }
        return String.format("GSV-%s", clean.replace(" ", "-"));
    }
}
