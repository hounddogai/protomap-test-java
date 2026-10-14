package com.acme.finance.taxops.provision.metric;

import java.util.List;

public record TieredProvisionBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ProvisionBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
