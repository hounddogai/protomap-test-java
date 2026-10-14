package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingPeriodCloseSnapshotPinnedGuardRule(int limit) implements RollingPeriodCloseSnapshotRule {
    @Override
    public List<String> check(RollingPeriodCloseSnapshot item) {
        if (item.isPinned() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while pinned", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
