package com.acme.finance.spendctl.approvalchain.recorditem;

public record MinimumApprovalChainSlotAdjuster(double minimum) implements ApprovalChainSlotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
