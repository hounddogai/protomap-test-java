package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementWindowAdjuster(double step) implements BankStatementWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
