package com.acme.finance.taxops.taxlot.group;

public record MinimumDefaultTaxLotGroupAdjuster(double minimum) implements DefaultTaxLotGroupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultTaxLotGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
