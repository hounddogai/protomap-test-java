package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
