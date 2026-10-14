package com.acme.finance.taxops.taxlot.allocation;

public record MinimumTaxLotSummaryAdjuster(double minimum) implements TaxLotSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
