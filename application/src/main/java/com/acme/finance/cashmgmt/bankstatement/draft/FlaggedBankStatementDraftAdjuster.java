package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBankStatementDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements BankStatementDraftStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BankStatementDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
