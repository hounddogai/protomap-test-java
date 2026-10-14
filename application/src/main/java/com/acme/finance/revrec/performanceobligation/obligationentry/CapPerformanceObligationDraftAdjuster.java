package com.acme.finance.revrec.performanceobligation.obligationentry;

public record CapPerformanceObligationDraftAdjuster(double cap) implements PerformanceObligationDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationDraft item, double value) {
        return Math.min(value, cap);
    }
}
