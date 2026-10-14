package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public record GlobalPeriodCloseMappingActiveGuardRule(int limit) implements GlobalPeriodCloseMappingRule {
    @Override
    public List<String> check(GlobalPeriodCloseMapping item) {
        if (item.isActive() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while active", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
