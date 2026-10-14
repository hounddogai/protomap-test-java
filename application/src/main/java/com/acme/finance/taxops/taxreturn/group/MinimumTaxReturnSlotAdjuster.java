package com.acme.finance.taxops.taxreturn.group;

public record MinimumTaxReturnSlotAdjuster(double minimum) implements TaxReturnSlotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
