package com.acme.finance.spendctl.approvalchain.chainquota;

public record CapStrictApprovalChainQuotaAdjuster(double cap) implements StrictApprovalChainQuotaStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictApprovalChainQuota item, double value) {
        return Math.min(value, cap);
    }
}
