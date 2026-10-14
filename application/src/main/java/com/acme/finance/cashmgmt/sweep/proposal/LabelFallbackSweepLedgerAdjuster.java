package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.Map;

public record LabelFallbackSweepLedgerAdjuster(Map<String, Double> factors) implements FallbackSweepLedgerModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FallbackSweepLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
