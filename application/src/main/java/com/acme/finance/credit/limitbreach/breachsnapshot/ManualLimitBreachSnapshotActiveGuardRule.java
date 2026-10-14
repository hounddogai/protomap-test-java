package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachSnapshotActiveGuardRule(int limit) implements ManualLimitBreachSnapshotRule {
    @Override
    public List<String> check(ManualLimitBreachSnapshot item) {
        if (item.isActive() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while active", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
