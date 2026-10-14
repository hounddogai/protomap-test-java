package com.acme.finance.investor.nav.recorditem;

public record MinimumManualNavRecordAdjuster(double minimum) implements ManualNavRecordAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualNavRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
