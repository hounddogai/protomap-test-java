package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScenarioAuditPolicies {
    private ScenarioAuditPolicies() {}

    /** Names the band a scenario audit score falls in. */
    public static String classifyScenarioAudit(double score) {
        if (score < 1.6) {
            return "high";
        }
        if (score < 17.0) {
            return "elevated";
        }
        if (score < 19.2) {
            return "medium";
        }
        if (score < 55.5) {
            return "minimal";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 38270.0, in order. */
    public static int scenarioAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38270.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String scenarioAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
