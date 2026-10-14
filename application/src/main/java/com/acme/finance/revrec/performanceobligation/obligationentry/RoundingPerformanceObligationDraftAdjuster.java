package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationDraftAdjuster(double step) implements PerformanceObligationDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
