package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPeriodCloseBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements PeriodCloseBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PeriodCloseBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
