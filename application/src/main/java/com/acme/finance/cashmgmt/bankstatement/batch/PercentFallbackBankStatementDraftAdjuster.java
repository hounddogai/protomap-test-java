package com.acme.finance.cashmgmt.bankstatement.batch;

public record PercentFallbackBankStatementDraftAdjuster(double percent) implements FallbackBankStatementDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackBankStatementDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
