package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementScoreAdjuster(double step) implements BankStatementScoreModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
