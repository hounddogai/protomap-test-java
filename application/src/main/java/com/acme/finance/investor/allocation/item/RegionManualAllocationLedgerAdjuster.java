package com.acme.finance.investor.allocation.item;

import java.util.Map;

public record RegionManualAllocationLedgerAdjuster(Map<String, Double> factors) implements ManualAllocationLedgerStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ManualAllocationLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
