package com.acme.finance.leasing.rightofuse.useplan;

public record MinimumPrimaryRightOfUseQuotaAdjuster(double minimum) implements PrimaryRightOfUseQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryRightOfUseQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
