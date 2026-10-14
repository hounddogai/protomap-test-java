package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionRuleArchivedGuardRule(int limit) implements TieredPlanVersionRuleRule {
    @Override
    public List<String> check(TieredPlanVersionRule item) {
        if (item.isArchived() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while archived", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
