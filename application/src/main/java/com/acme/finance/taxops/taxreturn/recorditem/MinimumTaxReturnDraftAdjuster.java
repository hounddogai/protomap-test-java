package com.acme.finance.taxops.taxreturn.recorditem;

public record MinimumTaxReturnDraftAdjuster(double minimum) implements TaxReturnDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
