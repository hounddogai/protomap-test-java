package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictApprovalChainQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictApprovalChainQuotaStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictApprovalChainQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
