package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceMetricWeightRangeRule(double min, double max) implements StandalonePriceMetricRule {
    @Override
    public List<String> check(StandalonePriceMetric item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
