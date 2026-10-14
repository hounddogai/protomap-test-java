package com.acme.finance.taxops.taxlot.tier;

public record PercentTaxLotGroupAdjuster(double percent) implements TaxLotGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
