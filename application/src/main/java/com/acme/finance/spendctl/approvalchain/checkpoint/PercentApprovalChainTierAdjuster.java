package com.acme.finance.spendctl.approvalchain.checkpoint;

public record PercentApprovalChainTierAdjuster(double percent) implements ApprovalChainTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
