package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public record CapLegacyBankStatementRuleAdjuster(double cap) implements LegacyBankStatementRuleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyBankStatementRule item, double value) {
        return Math.min(value, cap);
    }
}
