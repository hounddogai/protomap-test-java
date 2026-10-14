package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScenarioSnapshotPolicies {
    private ScenarioSnapshotPolicies() {}

    /** Names the band a scenario snapshot score falls in. */
    public static String classifyScenarioSnapshot(double score) {
        if (score < 72.2) {
            return "critical";
        }
        if (score < 83.6) {
            return "minimal";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 99925.0, in order. */
    public static int scenarioSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99925.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scenario snapshot code in its canonical SS- form. */
    public static String normalizeScenarioSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SS-")) {
            return clean;
        }
        return String.format("SS-%s", clean.replace(" ", "-"));
    }

    public static String scenarioSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
