package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationCycleActiveGuardRule(
        double limit) implements BatchedPerformanceObligationCycleRule {
    @Override
    public List<String> check(BatchedPerformanceObligationCycle item) {
        if (item.isActive() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while active", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
