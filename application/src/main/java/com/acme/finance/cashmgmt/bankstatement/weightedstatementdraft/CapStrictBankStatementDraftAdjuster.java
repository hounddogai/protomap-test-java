package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record CapStrictBankStatementDraftAdjuster(double cap) implements StrictBankStatementDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictBankStatementDraft item, double value) {
        return Math.min(value, cap);
    }
}
