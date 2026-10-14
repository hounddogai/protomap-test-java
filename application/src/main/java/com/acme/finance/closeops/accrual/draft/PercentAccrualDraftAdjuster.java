package com.acme.finance.closeops.accrual.draft;

public record PercentAccrualDraftAdjuster(double percent) implements AccrualDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
