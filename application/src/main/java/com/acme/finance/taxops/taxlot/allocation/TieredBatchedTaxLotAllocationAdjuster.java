package com.acme.finance.taxops.taxlot.allocation;

import java.util.List;

public record TieredBatchedTaxLotAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedTaxLotAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedTaxLotAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
