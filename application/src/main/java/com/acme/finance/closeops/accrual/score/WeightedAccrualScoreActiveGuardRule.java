package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public record WeightedAccrualScoreActiveGuardRule(int limit) implements WeightedAccrualScoreRule {
    @Override
    public List<String> check(WeightedAccrualScore item) {
        if (item.isActive() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while active", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
