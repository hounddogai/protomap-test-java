package com.acme.finance.investor.fund.ledger;

public record MinimumFundLedgerAdjuster(double minimum) implements FundLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
