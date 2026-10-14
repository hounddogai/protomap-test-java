package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedFundPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedFundPlanFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedFundPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
