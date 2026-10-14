package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScheduleSnapshotRules {
    private LegacyScheduleSnapshotRules() {}

    public static LegacyScheduleSnapshotValidator defaultLegacyScheduleSnapshotValidator() {
        return new LegacyScheduleSnapshotValidator(
                new ArrayList<>(List.of(
                        new LegacyScheduleSnapshotRequiredTitleRule("legacy schedule snapshot needs this field"),
                        new LegacyScheduleSnapshotActiveGuardRule(3.3),
                        new LegacyScheduleSnapshotRequiredNotesRule("legacy schedule snapshot needs an entry"),
                        new LegacyScheduleSnapshotSummaryLengthRule(64),
                        new LegacyScheduleSnapshotAllowedTitleRule(new ArrayList<>(List.of("pending", "capped", "scheduled"))))));
    }
}
