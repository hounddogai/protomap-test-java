package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedApprovalChainAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements ApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ApprovalChainAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
