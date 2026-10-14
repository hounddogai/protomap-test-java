package com.acme.finance.regreport.validation.milestone;

public record PercentFallbackValidationDraftAdjuster(double percent) implements FallbackValidationDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackValidationDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
