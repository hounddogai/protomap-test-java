package com.acme.finance.spendctl.approvalchain.summary;

public record PercentCappedApprovalChainCheckpointAdjuster(
        double percent) implements CappedApprovalChainCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedApprovalChainCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
