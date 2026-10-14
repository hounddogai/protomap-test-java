package com.acme.finance.regreport.filing.metric;

import java.util.List;

public record TieredScheduledFilingLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledFilingLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledFilingLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
