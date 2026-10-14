package com.acme.finance.taxops.provision.preference;

import java.util.List;

public record TieredRollingProvisionSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingProvisionSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
