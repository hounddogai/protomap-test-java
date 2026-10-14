package com.acme.finance.taxops.taxlot.group;

public record PercentDefaultTaxLotGroupAdjuster(double percent) implements DefaultTaxLotGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultTaxLotGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
