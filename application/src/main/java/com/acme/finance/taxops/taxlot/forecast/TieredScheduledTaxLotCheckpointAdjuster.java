package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;

public record TieredScheduledTaxLotCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledTaxLotCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
