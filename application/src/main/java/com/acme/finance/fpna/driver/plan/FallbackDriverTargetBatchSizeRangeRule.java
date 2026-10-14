package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackDriverTargetBatchSizeRangeRule(int min, int max) implements FallbackDriverTargetRule {
    @Override
    public List<String> check(FallbackDriverTarget item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
