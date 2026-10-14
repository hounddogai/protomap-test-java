package com.acme.finance.taxops.taxlot.allocation;

public record PercentTaxLotSummaryAdjuster(double percent) implements TaxLotSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
