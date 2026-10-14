package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledPeriodCloseClaimEngines {
    private ScheduledPeriodCloseClaimEngines() {}

    public static ScheduledPeriodCloseClaimEngine defaultScheduledPeriodCloseClaimEngine(Registry flags) {
        return new ScheduledPeriodCloseClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledPeriodCloseClaimAdjuster(flags, "scheduled-period-close-claim-default", -6.5),
                        new ScheduledPeriodCloseClaimSequenceOffsetAdjuster(1.65),
                        new MinimumScheduledPeriodCloseClaimAdjuster(29.7),
                        new PercentScheduledPeriodCloseClaimAdjuster(-1.5))),
                new ArrayList<>(),
                3.9,
                50816.4);
    }
}
