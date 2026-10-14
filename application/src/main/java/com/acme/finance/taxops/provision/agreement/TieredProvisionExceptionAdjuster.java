package com.acme.finance.taxops.provision.agreement;

import java.util.List;

public record TieredProvisionExceptionAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionException item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
