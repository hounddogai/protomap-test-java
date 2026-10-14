package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public record PercentLegacyBankStatementRuleAdjuster(double percent) implements LegacyBankStatementRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyBankStatementRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
