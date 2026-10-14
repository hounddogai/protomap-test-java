package com.acme.finance.spendctl.approvalchain.overrideitem;

public record CapScheduledApprovalChainOverrideAdjuster(double cap) implements ScheduledApprovalChainOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledApprovalChainOverride item, double value) {
        return Math.min(value, cap);
    }
}
