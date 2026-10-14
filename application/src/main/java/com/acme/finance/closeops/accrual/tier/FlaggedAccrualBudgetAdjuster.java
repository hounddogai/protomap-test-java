package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAccrualBudgetAdjuster(Registry flags, String flag, double percent) implements AccrualBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AccrualBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
