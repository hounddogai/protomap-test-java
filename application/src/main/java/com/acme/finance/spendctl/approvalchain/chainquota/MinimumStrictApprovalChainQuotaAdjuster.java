package com.acme.finance.spendctl.approvalchain.chainquota;

public record MinimumStrictApprovalChainQuotaAdjuster(double minimum) implements StrictApprovalChainQuotaStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictApprovalChainQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
