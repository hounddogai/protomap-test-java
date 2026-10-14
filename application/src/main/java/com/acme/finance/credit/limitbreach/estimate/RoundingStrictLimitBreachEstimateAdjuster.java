package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictLimitBreachEstimateAdjuster(double step) implements StrictLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictLimitBreachEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
