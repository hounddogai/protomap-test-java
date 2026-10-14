package com.acme.finance.leasing.amortization.cycle;

public record MinimumStrictAmortizationRecordAdjuster(double minimum) implements StrictAmortizationRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictAmortizationRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
