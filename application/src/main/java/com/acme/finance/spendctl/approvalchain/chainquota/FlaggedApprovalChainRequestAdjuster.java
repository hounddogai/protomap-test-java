package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.flags.Registry;

public record FlaggedApprovalChainRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements ApprovalChainRequestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ApprovalChainRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
