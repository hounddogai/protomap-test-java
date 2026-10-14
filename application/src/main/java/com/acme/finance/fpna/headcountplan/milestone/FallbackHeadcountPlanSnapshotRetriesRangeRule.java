package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanSnapshotRetriesRangeRule(
        int min,
        int max) implements FallbackHeadcountPlanSnapshotRule {
    @Override
    public List<String> check(FallbackHeadcountPlanSnapshot item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
