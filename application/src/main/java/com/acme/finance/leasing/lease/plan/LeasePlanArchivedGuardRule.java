package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record LeasePlanArchivedGuardRule(double limit) implements LeasePlanRule {
    @Override
    public List<String> check(LeasePlan item) {
        if (item.isArchived() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while archived", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
