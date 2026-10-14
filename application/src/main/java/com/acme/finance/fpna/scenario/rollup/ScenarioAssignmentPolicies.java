package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScenarioAssignmentPolicies {
    private ScenarioAssignmentPolicies() {}

    /** Puts a scenario assignment code in its canonical SA- form. */
    public static String normalizeScenarioAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SA-")) {
            return clean;
        }
        return String.format("SA-%s", clean.replace(" ", "-"));
    }

    public static double scenarioAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 19055.0, in order. */
    public static int scenarioAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19055.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
