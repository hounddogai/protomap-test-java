package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanBundleBatchSizeRangeRule(
        int min,
        int max) implements FallbackHeadcountPlanBundleRule {
    @Override
    public List<String> check(FallbackHeadcountPlanBundle item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
