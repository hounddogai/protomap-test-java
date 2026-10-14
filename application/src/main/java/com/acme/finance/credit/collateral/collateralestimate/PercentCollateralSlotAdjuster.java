package com.acme.finance.credit.collateral.collateralestimate;

public record PercentCollateralSlotAdjuster(double percent) implements CollateralSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
