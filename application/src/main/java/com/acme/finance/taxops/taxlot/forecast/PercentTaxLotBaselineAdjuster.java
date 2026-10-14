package com.acme.finance.taxops.taxlot.forecast;

public record PercentTaxLotBaselineAdjuster(double percent) implements TaxLotBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
