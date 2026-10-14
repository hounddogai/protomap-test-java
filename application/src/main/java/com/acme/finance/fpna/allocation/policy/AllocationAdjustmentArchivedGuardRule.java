package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record AllocationAdjustmentArchivedGuardRule(double limit) implements AllocationAdjustmentRule {
    @Override
    public List<String> check(AllocationAdjustment item) {
        if (item.isArchived() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while archived", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
