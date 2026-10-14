package com.acme.finance.credit.covenant.template;

import java.util.List;

public record TieredCovenantTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CovenantTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CovenantTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
