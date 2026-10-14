package com.acme.finance.spendctl.approvalchain.summary;

public record StrictApprovalChainSummaryRetriesOffsetAdjuster(double weight) implements StrictApprovalChainSummaryStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(StrictApprovalChainSummary item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
