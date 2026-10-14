package com.acme.finance.closeops.periodclose.tier;

public record MinimumGlobalPeriodCloseNoticeAdjuster(double minimum) implements GlobalPeriodCloseNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalPeriodCloseNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
