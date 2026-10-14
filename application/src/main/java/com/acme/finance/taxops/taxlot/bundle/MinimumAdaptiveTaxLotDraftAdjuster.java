package com.acme.finance.taxops.taxlot.bundle;

public record MinimumAdaptiveTaxLotDraftAdjuster(double minimum) implements AdaptiveTaxLotDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveTaxLotDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
