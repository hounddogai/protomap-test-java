package com.acme.finance.taxops.taxlot.tier;

public record MinimumTaxLotGroupAdjuster(double minimum) implements TaxLotGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
