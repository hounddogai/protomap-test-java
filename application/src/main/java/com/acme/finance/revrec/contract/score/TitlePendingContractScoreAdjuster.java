package com.acme.finance.revrec.contract.score;

import java.util.Map;

public record TitlePendingContractScoreAdjuster(Map<String, Double> factors) implements PendingContractScoreAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingContractScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
