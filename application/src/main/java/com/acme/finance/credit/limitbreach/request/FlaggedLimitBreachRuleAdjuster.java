package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachRuleAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
