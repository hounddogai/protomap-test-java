package com.acme.finance.leasing.rightofuse.userollup;

public record MinimumRightOfUseQuotaAdjuster(double minimum) implements RightOfUseQuotaFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
