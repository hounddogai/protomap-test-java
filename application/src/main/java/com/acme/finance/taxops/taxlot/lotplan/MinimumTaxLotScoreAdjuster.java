package com.acme.finance.taxops.taxlot.lotplan;

public record MinimumTaxLotScoreAdjuster(double minimum) implements TaxLotScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
