package com.acme.finance.investor.nav.threshold;

import java.util.List;

public record TieredNavTemplateAdjuster(List<Double> bounds, List<Double> rates) implements NavTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NavTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
