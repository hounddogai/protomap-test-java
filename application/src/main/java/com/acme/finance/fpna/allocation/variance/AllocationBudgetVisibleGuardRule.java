package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationBudgetVisibleGuardRule(int limit) implements AllocationBudgetRule {
    @Override
    public List<String> check(AllocationBudget item) {
        if (item.isVisible() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while visible", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
