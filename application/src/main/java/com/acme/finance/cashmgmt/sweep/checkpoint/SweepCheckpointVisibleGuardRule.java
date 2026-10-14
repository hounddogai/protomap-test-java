package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record SweepCheckpointVisibleGuardRule(int limit) implements SweepCheckpointRule {
    @Override
    public List<String> check(SweepCheckpoint item) {
        if (item.isVisible() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while visible", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
