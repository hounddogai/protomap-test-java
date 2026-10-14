package com.acme.finance.leasing.amortization.amortizationdraft;

public record CapRegionalAmortizationDraftAdjuster(double cap) implements RegionalAmortizationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAmortizationDraft item, double value) {
        return Math.min(value, cap);
    }
}
