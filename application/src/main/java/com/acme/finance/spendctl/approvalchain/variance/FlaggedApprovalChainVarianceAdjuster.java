package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedApprovalChainVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements ApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ApprovalChainVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
