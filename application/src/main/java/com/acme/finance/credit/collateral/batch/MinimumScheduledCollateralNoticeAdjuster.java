package com.acme.finance.credit.collateral.batch;

public record MinimumScheduledCollateralNoticeAdjuster(double minimum) implements ScheduledCollateralNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledCollateralNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
