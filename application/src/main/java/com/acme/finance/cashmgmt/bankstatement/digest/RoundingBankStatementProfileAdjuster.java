package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementProfileAdjuster(double step) implements BankStatementProfileFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
