package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingBankStatementDraftAdjuster(double step) implements RollingBankStatementDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingBankStatementDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
