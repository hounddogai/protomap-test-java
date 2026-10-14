package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScenarioQuotaPolicies {
    private ScenarioQuotaPolicies() {}

    public static int scenarioQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String scenarioQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a scenario quota code in its canonical SQ- form. */
    public static String normalizeScenarioQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SQ-")) {
            return clean;
        }
        return String.format("SQ-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 57002.0, in order. */
    public static int scenarioQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57002.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
