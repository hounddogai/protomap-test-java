package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public record SweepPlanArchivedGuardRule(double limit) implements SweepPlanRule {
    @Override
    public List<String> check(SweepPlan item) {
        if (item.isArchived() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while archived", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
