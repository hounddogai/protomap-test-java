package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavAdjustmentPinnedGuardRule(double limit) implements NavAdjustmentRule {
    @Override
    public List<String> check(NavAdjustment item) {
        if (item.isPinned() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while pinned", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
