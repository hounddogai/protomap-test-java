package com.acme.finance.regreport.validation.target;

public record CapValidationDraftAdjuster(double cap) implements ValidationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationDraft item, double value) {
        return Math.min(value, cap);
    }
}
