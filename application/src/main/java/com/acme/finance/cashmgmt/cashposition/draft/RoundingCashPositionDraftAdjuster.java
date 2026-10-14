package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionDraftAdjuster(double step) implements CashPositionDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
