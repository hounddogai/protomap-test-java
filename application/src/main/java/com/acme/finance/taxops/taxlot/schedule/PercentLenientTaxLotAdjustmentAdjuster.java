package com.acme.finance.taxops.taxlot.schedule;

public record PercentLenientTaxLotAdjustmentAdjuster(double percent) implements LenientTaxLotAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientTaxLotAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
