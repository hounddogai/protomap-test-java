package com.acme.finance.taxops.provision.exception;

import java.util.List;

public record TieredTieredProvisionProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredProvisionProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredProvisionProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
