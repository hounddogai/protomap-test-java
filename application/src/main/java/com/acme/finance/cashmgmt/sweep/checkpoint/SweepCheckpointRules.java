package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class SweepCheckpointRules {
    private SweepCheckpointRules() {}

    public static SweepCheckpointValidator defaultSweepCheckpointValidator() {
        return new SweepCheckpointValidator(
                new ArrayList<>(List.of(
                        new SweepCheckpointCodePrefixRule("REF"),
                        new SweepCheckpointRequiredTitleRule("sweep checkpoint needs this field"),
                        new SweepCheckpointWindowDaysRangeRule(16, 64),
                        new SweepCheckpointMinimumRangeRule(7.5, 901.7),
                        new SweepCheckpointVisibleGuardRule(64))));
    }
}
