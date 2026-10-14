package com.acme.finance.cashmgmt.cashposition.draft;

public record MinimumCashPositionDraftAdjuster(double minimum) implements CashPositionDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
