package com.acme.finance.spendctl.approvalchain.snapshot;

public record PercentApprovalChainGroupAdjuster(double percent) implements ApprovalChainGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
