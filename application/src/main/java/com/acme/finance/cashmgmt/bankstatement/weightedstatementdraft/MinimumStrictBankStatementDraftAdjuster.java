package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record MinimumStrictBankStatementDraftAdjuster(double minimum) implements StrictBankStatementDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictBankStatementDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
