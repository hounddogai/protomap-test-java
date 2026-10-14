package com.acme.finance.taxops.taxlot.cycle;

public record MinimumTaxLotCycleAdjuster(double minimum) implements TaxLotCycleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
