package com.acme.finance.taxops.filing.filingentry;

public record MinimumFilingSlotAdjuster(double minimum) implements FilingSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
