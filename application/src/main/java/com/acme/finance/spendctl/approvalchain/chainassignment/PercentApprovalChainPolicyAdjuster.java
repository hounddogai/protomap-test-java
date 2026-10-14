package com.acme.finance.spendctl.approvalchain.chainassignment;

public record PercentApprovalChainPolicyAdjuster(double percent) implements ApprovalChainPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
