package com.acme.finance.taxops.filing.allocation;

import java.util.List;

public record TieredScheduledFilingRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledFilingRuleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledFilingRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
