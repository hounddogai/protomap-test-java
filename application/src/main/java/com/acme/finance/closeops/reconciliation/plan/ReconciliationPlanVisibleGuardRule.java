package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPlanVisibleGuardRule(double limit) implements ReconciliationPlanRule {
    @Override
    public List<String> check(ReconciliationPlan item) {
        if (item.isVisible() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while visible", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
