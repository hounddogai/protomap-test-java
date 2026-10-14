package com.acme.finance.closeops.accrual.estimate;

public record MinimumAccrualSegmentAdjuster(double minimum) implements AccrualSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
