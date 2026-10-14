package com.acme.finance.investor.allocation.item;

import java.util.List;

public record TieredManualAllocationLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualAllocationLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualAllocationLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
