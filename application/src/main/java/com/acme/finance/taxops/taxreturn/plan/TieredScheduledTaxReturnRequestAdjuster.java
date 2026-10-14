package com.acme.finance.taxops.taxreturn.plan;

import java.util.List;

public record TieredScheduledTaxReturnRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledTaxReturnRequestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledTaxReturnRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
