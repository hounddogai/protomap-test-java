package com.acme.finance.leasing.rightofuse.proposal;

public record MinimumAdaptiveRightOfUseQuotaAdjuster(double minimum) implements AdaptiveRightOfUseQuotaStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveRightOfUseQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
