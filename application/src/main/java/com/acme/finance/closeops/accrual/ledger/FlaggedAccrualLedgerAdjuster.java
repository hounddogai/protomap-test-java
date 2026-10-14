package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAccrualLedgerAdjuster(Registry flags, String flag, double percent) implements AccrualLedgerStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AccrualLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
