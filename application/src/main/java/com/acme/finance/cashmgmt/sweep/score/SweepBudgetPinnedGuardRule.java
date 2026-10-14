package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public record SweepBudgetPinnedGuardRule(double limit) implements SweepBudgetRule {
    @Override
    public List<String> check(SweepBudget item) {
        if (item.isPinned() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while pinned", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
