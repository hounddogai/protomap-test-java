package com.acme.finance.taxops.taxlot.batch;

public record PercentTaxLotRuleAdjuster(double percent) implements TaxLotRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
