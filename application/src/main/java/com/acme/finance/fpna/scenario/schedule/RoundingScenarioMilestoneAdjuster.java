package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioMilestoneAdjuster(double step) implements ScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
