package com.acme.finance.spendctl.approvalchain.chainoverride;

public record PercentApprovalChainMilestoneAdjuster(double percent) implements ApprovalChainMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
