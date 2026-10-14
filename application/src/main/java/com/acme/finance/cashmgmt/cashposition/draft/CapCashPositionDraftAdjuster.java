package com.acme.finance.cashmgmt.cashposition.draft;

public record CapCashPositionDraftAdjuster(double cap) implements CashPositionDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionDraft item, double value) {
        return Math.min(value, cap);
    }
}
