package com.acme.finance.spendctl.spendlimit.proposal;

public record CapSpendLimitLedgerAdjuster(double cap) implements SpendLimitLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitLedger item, double value) {
        return Math.min(value, cap);
    }
}
