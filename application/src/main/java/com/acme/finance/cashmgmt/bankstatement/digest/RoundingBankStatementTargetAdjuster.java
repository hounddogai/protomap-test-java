package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementTargetAdjuster(double step) implements BankStatementTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
