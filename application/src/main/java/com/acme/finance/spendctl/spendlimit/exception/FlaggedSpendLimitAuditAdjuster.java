package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
