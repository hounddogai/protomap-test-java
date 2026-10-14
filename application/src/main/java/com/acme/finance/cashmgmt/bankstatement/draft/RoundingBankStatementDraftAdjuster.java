package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementDraftAdjuster(double step) implements BankStatementDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
