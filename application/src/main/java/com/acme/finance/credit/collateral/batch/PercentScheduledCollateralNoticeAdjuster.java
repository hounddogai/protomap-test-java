package com.acme.finance.credit.collateral.batch;

public record PercentScheduledCollateralNoticeAdjuster(double percent) implements ScheduledCollateralNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCollateralNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
