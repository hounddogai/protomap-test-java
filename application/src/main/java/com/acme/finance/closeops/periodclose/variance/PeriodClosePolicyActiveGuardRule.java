package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record PeriodClosePolicyActiveGuardRule(int limit) implements PeriodClosePolicyRule {
    @Override
    public List<String> check(PeriodClosePolicy item) {
        if (item.isActive() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while active", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
