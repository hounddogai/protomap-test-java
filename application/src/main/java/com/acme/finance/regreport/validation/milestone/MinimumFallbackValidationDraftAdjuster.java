package com.acme.finance.regreport.validation.milestone;

public record MinimumFallbackValidationDraftAdjuster(double minimum) implements FallbackValidationDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackValidationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
