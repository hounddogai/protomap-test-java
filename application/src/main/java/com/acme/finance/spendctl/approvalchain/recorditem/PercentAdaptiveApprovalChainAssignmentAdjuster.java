package com.acme.finance.spendctl.approvalchain.recorditem;

public record PercentAdaptiveApprovalChainAssignmentAdjuster(
        double percent) implements AdaptiveApprovalChainAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveApprovalChainAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
