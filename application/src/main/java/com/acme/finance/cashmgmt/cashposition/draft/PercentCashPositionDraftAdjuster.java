package com.acme.finance.cashmgmt.cashposition.draft;

public record PercentCashPositionDraftAdjuster(double percent) implements CashPositionDraftModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
