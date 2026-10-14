package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitRuleAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitRuleModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
