package com.acme.finance.leasing.renewal.group;

import java.util.List;

public record TieredTieredRenewalGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredRenewalGroupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredRenewalGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
