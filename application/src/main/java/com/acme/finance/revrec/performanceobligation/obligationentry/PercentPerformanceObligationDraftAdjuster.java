package com.acme.finance.revrec.performanceobligation.obligationentry;

public record PercentPerformanceObligationDraftAdjuster(double percent) implements PerformanceObligationDraftModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
