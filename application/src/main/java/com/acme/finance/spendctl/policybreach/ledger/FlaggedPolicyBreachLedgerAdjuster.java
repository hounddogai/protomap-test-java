package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPolicyBreachLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements PolicyBreachLedgerStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PolicyBreachLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
