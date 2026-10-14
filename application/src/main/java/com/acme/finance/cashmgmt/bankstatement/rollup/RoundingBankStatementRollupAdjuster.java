package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementRollupAdjuster(double step) implements BankStatementRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
