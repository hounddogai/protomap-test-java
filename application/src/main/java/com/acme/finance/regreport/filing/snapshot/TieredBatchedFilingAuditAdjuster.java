package com.acme.finance.regreport.filing.snapshot;

import java.util.List;

public record TieredBatchedFilingAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedFilingAuditStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedFilingAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
