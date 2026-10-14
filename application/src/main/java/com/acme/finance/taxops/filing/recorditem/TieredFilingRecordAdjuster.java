package com.acme.finance.taxops.filing.recorditem;

import java.util.List;

public record TieredFilingRecordAdjuster(List<Double> bounds, List<Double> rates) implements FilingRecordStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
