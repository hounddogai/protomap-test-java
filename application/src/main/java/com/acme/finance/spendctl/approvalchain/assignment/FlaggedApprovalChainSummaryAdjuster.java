package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedApprovalChainSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements ApprovalChainSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ApprovalChainSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
