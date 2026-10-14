package com.acme.finance.investor.nav.recorditem;

public record MinimumGlobalNavBatchAdjuster(double minimum) implements GlobalNavBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalNavBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
