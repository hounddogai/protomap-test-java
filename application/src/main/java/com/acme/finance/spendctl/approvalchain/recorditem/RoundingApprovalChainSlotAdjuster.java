package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainSlotAdjuster(double step) implements ApprovalChainSlotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
