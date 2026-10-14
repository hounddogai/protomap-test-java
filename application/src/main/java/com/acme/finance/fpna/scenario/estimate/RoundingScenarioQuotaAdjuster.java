package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioQuotaAdjuster(double step) implements ScenarioQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
