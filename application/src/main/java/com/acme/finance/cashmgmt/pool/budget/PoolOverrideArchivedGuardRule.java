package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record PoolOverrideArchivedGuardRule(int limit) implements PoolOverrideRule {
    @Override
    public List<String> check(PoolOverride item) {
        if (item.isArchived() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while archived", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
