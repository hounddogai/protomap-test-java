package com.acme.finance.spendctl.approvalchain.checkpoint;

public record ApprovalChainTierRetriesOffsetAdjuster(double weight) implements ApprovalChainTierFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainTier item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
