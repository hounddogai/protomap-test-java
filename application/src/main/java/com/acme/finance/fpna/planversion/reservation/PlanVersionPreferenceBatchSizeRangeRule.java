package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionPreferenceBatchSizeRangeRule(int min, int max) implements PlanVersionPreferenceRule {
    @Override
    public List<String> check(PlanVersionPreference item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
