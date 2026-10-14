package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBankStatementPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements BankStatementPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BankStatementPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
