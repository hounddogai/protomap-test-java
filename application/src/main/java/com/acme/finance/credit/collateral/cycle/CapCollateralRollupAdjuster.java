package com.acme.finance.credit.collateral.cycle;

public record CapCollateralRollupAdjuster(double cap) implements CollateralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralRollup item, double value) {
        return Math.min(value, cap);
    }
}
