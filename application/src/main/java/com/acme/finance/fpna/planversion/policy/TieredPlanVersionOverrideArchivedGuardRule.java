package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionOverrideArchivedGuardRule(double limit) implements TieredPlanVersionOverrideRule {
    @Override
    public List<String> check(TieredPlanVersionOverride item) {
        if (item.isArchived() && item.getMaximum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("maximum %s exceeds %s while archived", item.getMaximum(), limit)));
        }
        return new ArrayList<>();
    }
}
