package com.acme.finance.spendctl.approvalchain.profile;

public record CapApprovalChainThresholdAdjuster(double cap) implements ApprovalChainThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainThreshold item, double value) {
        return Math.min(value, cap);
    }
}
