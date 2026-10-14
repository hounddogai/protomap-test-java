package com.acme.finance.credit.collateral.estimate;

public record PercentScheduledCollateralScoreAdjuster(double percent) implements ScheduledCollateralScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCollateralScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
