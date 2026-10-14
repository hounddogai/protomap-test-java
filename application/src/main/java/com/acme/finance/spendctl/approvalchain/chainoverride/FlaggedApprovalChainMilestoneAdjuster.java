package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.flags.Registry;

public record FlaggedApprovalChainMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements ApprovalChainMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ApprovalChainMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
