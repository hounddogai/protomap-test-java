package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record NavAllocationPinnedGuardRule(double limit) implements NavAllocationRule {
    @Override
    public List<String> check(NavAllocation item) {
        if (item.isPinned() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while pinned", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
