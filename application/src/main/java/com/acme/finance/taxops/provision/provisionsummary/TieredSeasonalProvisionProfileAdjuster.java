package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;

public record TieredSeasonalProvisionProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalProvisionProfileModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalProvisionProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
