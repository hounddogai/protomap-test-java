package com.acme.finance.regreport.template.exception;

import java.util.List;

public record TieredRegionalTemplateDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalTemplateDigestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalTemplateDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
