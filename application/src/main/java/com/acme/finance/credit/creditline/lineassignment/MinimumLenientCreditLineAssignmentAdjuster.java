package com.acme.finance.credit.creditline.lineassignment;

public record MinimumLenientCreditLineAssignmentAdjuster(double minimum) implements LenientCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientCreditLineAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
