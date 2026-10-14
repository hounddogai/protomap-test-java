package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingPeriodCloseSnapshotRequiredTitleRule(String message) implements RollingPeriodCloseSnapshotRule {
    @Override
    public List<String> check(RollingPeriodCloseSnapshot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
