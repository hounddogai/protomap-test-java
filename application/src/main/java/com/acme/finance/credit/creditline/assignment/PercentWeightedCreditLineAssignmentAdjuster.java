package com.acme.finance.credit.creditline.assignment;

public record PercentWeightedCreditLineAssignmentAdjuster(double percent) implements WeightedCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedCreditLineAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
