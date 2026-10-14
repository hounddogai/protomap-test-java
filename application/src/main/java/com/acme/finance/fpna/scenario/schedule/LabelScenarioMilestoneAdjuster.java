package com.acme.finance.fpna.scenario.schedule;

import java.util.Map;

public record LabelScenarioMilestoneAdjuster(Map<String, Double> factors) implements ScenarioMilestoneStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScenarioMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
