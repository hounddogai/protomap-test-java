package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAssignmentVisibleGuardRule(int limit) implements LimitBreachAssignmentRule {
    @Override
    public List<String> check(LimitBreachAssignment item) {
        if (item.isVisible() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while visible", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
