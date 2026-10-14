package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public record VariancePreferenceBatchSizeRangeRule(int min, int max) implements VariancePreferenceRule {
    @Override
    public List<String> check(VariancePreference item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
