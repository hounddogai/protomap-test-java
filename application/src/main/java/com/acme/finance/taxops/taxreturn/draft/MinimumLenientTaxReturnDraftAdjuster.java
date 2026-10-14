package com.acme.finance.taxops.taxreturn.draft;

public record MinimumLenientTaxReturnDraftAdjuster(double minimum) implements LenientTaxReturnDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientTaxReturnDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
