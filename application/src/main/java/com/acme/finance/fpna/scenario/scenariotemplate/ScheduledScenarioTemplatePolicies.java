package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledScenarioTemplatePolicies {
    private ScheduledScenarioTemplatePolicies() {}

    /** Names the band a scheduled scenario template score falls in. */
    public static String classifyScheduledScenarioTemplate(double score) {
        if (score < 25.4) {
            return "medium";
        }
        if (score < 89.7) {
            return "watch";
        }
        return "high";
    }

    public static double scheduledScenarioTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
