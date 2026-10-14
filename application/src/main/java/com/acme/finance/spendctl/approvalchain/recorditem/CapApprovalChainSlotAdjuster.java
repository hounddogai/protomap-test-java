package com.acme.finance.spendctl.approvalchain.recorditem;

public record CapApprovalChainSlotAdjuster(double cap) implements ApprovalChainSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainSlot item, double value) {
        return Math.min(value, cap);
    }
}
