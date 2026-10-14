package com.acme.finance.taxops.withholding.estimate;

public record MinimumWithholdingDraftAdjuster(double minimum) implements WithholdingDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
