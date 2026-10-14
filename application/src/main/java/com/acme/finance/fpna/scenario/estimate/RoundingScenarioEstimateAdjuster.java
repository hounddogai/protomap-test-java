package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioEstimateAdjuster(double step) implements ScenarioEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
