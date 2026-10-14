package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementEntryAdjuster(double step) implements BankStatementEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
