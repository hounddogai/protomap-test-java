package com.acme.finance.revrec.standaloneprice.score;

import java.util.Map;

public record LabelPrimaryStandalonePriceScoreAdjuster(
        Map<String, Double> factors) implements PrimaryStandalonePriceScoreStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryStandalonePriceScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
