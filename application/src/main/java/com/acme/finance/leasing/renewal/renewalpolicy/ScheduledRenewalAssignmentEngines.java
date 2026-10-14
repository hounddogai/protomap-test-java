package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledRenewalAssignmentEngines {
    private ScheduledRenewalAssignmentEngines() {}

    public static ScheduledRenewalAssignmentEngine defaultScheduledRenewalAssignmentEngine(Registry flags) {
        return new ScheduledRenewalAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledRenewalAssignmentAdjuster(1.0),
                        new CapScheduledRenewalAssignmentAdjuster(29022.0),
                        new TieredScheduledRenewalAssignmentAdjuster(
                                new ArrayList<>(List.of(4798.0, 4846.0, 7256.0)),
                                new ArrayList<>(List.of(1.19, 0.94, 1.07))),
                        new ScheduledRenewalAssignmentUpdatedAtOffsetAdjuster(1.35),
                        new FlaggedScheduledRenewalAssignmentAdjuster(flags, "scheduled-renewal-assignment-global", 0.1))),
                new ArrayList<>(),
                0.7,
                91142.8);
    }
}
