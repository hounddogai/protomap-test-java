package com.acme.finance.spendctl.approvalchain.threshold;

public record MinimumGlobalApprovalChainPreferenceAdjuster(
        double minimum) implements GlobalApprovalChainPreferenceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalApprovalChainPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
