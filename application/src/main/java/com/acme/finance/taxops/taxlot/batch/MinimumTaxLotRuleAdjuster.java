package com.acme.finance.taxops.taxlot.batch;

public record MinimumTaxLotRuleAdjuster(double minimum) implements TaxLotRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
