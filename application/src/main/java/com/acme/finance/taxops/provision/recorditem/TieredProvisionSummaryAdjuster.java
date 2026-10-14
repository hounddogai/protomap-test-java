package com.acme.finance.taxops.provision.recorditem;

import java.util.List;

public record TieredProvisionSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ProvisionSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
