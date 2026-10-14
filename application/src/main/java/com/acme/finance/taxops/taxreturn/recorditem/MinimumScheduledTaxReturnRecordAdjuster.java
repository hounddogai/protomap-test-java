package com.acme.finance.taxops.taxreturn.recorditem;

public record MinimumScheduledTaxReturnRecordAdjuster(double minimum) implements ScheduledTaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledTaxReturnRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
