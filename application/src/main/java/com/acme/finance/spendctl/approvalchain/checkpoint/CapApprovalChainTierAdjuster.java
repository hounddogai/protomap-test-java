package com.acme.finance.spendctl.approvalchain.checkpoint;

public record CapApprovalChainTierAdjuster(double cap) implements ApprovalChainTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainTier item, double value) {
        return Math.min(value, cap);
    }
}
