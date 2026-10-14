package com.acme.finance.leasing.amortization.draft;

public record CapAmortizationDraftAdjuster(double cap) implements AmortizationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationDraft item, double value) {
        return Math.min(value, cap);
    }
}
