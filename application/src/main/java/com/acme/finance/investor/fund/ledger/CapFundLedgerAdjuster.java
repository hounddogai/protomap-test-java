package com.acme.finance.investor.fund.ledger;

public record CapFundLedgerAdjuster(double cap) implements FundLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundLedger item, double value) {
        return Math.min(value, cap);
    }
}
