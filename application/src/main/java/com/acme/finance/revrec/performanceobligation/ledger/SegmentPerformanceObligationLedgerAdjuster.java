package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.Map;

public record SegmentPerformanceObligationLedgerAdjuster(
        Map<String, Double> factors) implements PerformanceObligationLedgerFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PerformanceObligationLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
