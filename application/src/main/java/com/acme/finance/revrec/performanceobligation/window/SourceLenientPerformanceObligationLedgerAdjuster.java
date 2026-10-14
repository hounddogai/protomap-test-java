package com.acme.finance.revrec.performanceobligation.window;

import java.util.Map;

public record SourceLenientPerformanceObligationLedgerAdjuster(
        Map<String, Double> factors) implements LenientPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LenientPerformanceObligationLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
