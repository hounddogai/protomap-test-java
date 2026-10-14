package com.acme.finance.regreport.filing.filingsummary;

public record MinimumWeightedFilingPlanAdjuster(double minimum) implements WeightedFilingPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedFilingPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
