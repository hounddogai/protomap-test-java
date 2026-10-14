package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record WeightedScenarioCycleApprovedGuardRule(int limit) implements WeightedScenarioCycleRule {
    @Override
    public List<String> check(WeightedScenarioCycle item) {
        if (item.isApproved() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while approved", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
