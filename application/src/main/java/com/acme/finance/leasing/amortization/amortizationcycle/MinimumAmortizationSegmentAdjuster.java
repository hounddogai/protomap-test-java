package com.acme.finance.leasing.amortization.amortizationcycle;

public record MinimumAmortizationSegmentAdjuster(double minimum) implements AmortizationSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
