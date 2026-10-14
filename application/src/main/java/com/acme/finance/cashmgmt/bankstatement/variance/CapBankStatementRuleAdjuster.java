package com.acme.finance.cashmgmt.bankstatement.variance;

public record CapBankStatementRuleAdjuster(double cap) implements BankStatementRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementRule item, double value) {
        return Math.min(value, cap);
    }
}
