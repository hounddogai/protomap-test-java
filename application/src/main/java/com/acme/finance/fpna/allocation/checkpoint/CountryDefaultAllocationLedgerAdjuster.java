package com.acme.finance.fpna.allocation.checkpoint;

import java.util.Map;

public record CountryDefaultAllocationLedgerAdjuster(
        Map<String, Double> factors) implements DefaultAllocationLedgerStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(DefaultAllocationLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
