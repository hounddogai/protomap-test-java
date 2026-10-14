package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveApprovalChainAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveApprovalChainAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveApprovalChainAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
