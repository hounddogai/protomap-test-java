package com.acme.finance.leasing.amortization.notice;

public record MinimumAmortizationAssignmentAdjuster(double minimum) implements AmortizationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
