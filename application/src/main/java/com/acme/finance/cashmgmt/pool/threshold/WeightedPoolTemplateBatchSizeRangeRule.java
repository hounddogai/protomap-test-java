package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolTemplateBatchSizeRangeRule(int min, int max) implements WeightedPoolTemplateRule {
    @Override
    public List<String> check(WeightedPoolTemplate item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
