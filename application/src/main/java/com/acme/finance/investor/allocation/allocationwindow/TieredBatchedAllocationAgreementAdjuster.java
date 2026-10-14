package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;

public record TieredBatchedAllocationAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedAllocationAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedAllocationAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
