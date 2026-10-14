package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPolicyBreachNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements PolicyBreachNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PolicyBreachNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
