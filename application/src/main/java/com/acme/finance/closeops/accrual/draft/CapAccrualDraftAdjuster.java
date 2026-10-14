package com.acme.finance.closeops.accrual.draft;

public record CapAccrualDraftAdjuster(double cap) implements AccrualDraftAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualDraft item, double value) {
        return Math.min(value, cap);
    }
}
