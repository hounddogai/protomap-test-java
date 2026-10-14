package com.acme.finance.credit.creditline.profile;

public record MinimumDefaultCreditLineAssignmentAdjuster(double minimum) implements DefaultCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultCreditLineAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
