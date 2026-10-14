package com.acme.finance.taxops.taxlot.cycle;

public record MinimumPendingTaxLotDraftAdjuster(double minimum) implements PendingTaxLotDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingTaxLotDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
