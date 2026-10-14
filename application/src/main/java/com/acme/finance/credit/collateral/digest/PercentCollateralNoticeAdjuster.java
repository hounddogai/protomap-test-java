package com.acme.finance.credit.collateral.digest;

public record PercentCollateralNoticeAdjuster(double percent) implements CollateralNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
