package com.acme.finance.credit.rating.window;

import java.util.Map;

public record LocalePrimaryRatingWindowAdjuster(Map<String, Double> factors) implements PrimaryRatingWindowModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PrimaryRatingWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
