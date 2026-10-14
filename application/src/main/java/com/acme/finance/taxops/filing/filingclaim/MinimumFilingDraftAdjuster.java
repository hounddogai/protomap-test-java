package com.acme.finance.taxops.filing.filingclaim;

public record MinimumFilingDraftAdjuster(double minimum) implements FilingDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
