package com.acme.finance.spendctl.approvalchain.summary;

public record CappedApprovalChainCheckpointBookingDateOffsetAdjuster(
        double weight) implements CappedApprovalChainCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(CappedApprovalChainCheckpoint item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
