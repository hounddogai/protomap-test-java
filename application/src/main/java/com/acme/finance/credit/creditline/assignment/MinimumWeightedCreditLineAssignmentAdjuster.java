package com.acme.finance.credit.creditline.assignment;

public record MinimumWeightedCreditLineAssignmentAdjuster(double minimum) implements WeightedCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedCreditLineAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
