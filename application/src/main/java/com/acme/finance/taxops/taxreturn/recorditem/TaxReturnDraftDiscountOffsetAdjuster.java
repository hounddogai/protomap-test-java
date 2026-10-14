package com.acme.finance.taxops.taxreturn.recorditem;

public record TaxReturnDraftDiscountOffsetAdjuster(double weight) implements TaxReturnDraftModifier {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(TaxReturnDraft item, double value) {
        return value + item.getDiscount() * weight;
    }
}
