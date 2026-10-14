package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledFilingRuleAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledFilingRuleStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledFilingRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
