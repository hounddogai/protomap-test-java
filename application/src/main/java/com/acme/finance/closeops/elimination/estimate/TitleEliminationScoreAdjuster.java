package com.acme.finance.closeops.elimination.estimate;

import java.util.Map;

public record TitleEliminationScoreAdjuster(Map<String, Double> factors) implements EliminationScoreModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(EliminationScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
