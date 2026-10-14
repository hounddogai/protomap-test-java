package com.acme.finance.cashmgmt.bankstatement.draft;

public record CapBankStatementDraftAdjuster(double cap) implements BankStatementDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementDraft item, double value) {
        return Math.min(value, cap);
    }
}
