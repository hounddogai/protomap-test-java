package com.acme.finance.credit.collateral.digest;

public record MinimumCollateralNoticeAdjuster(double minimum) implements CollateralNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
