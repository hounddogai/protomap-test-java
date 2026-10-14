package com.acme.finance.cashmgmt.cashposition.draft;

public record CashPositionDraftTaxRateOffsetAdjuster(double weight) implements CashPositionDraftModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(CashPositionDraft item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
