package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackBankStatementDraftAdjuster(double step) implements FallbackBankStatementDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackBankStatementDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
