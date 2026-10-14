package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedFilingPlanAdjuster(double step) implements WeightedFilingPlanStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedFilingPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
