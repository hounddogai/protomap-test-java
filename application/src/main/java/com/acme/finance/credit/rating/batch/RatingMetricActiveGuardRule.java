package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public record RatingMetricActiveGuardRule(int limit) implements RatingMetricRule {
    @Override
    public List<String> check(RatingMetric item) {
        if (item.isActive() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while active", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
