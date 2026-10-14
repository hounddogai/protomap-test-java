package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;

public record TieredStatutoryReturnPlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StatutoryReturnPlanModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StatutoryReturnPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
