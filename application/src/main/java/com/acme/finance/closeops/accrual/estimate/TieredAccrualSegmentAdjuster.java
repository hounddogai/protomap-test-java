package com.acme.finance.closeops.accrual.estimate;

import java.util.List;

public record TieredAccrualSegmentAdjuster(List<Double> bounds, List<Double> rates) implements AccrualSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AccrualSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
