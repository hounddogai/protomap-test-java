package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementRuleAdjuster(double step) implements BankStatementRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
