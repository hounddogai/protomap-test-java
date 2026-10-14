package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundLedgerAdjuster(double step) implements FundLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
