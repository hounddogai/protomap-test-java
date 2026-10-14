package com.acme.finance.investor.fund.ledger;

public record PercentFundLedgerAdjuster(double percent) implements FundLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
