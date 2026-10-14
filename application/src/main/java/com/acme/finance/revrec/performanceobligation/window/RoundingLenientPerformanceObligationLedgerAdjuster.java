package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientPerformanceObligationLedgerAdjuster(
        double step) implements LenientPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientPerformanceObligationLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
