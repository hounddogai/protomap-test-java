package com.acme.finance.taxops.taxlot.forecast;

public record MinimumTaxLotBaselineAdjuster(double minimum) implements TaxLotBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
