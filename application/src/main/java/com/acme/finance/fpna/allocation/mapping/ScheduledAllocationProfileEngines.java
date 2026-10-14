package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledAllocationProfileEngines {
    private ScheduledAllocationProfileEngines() {}

    public static ScheduledAllocationProfileEngine defaultScheduledAllocationProfileEngine(Registry flags) {
        return new ScheduledAllocationProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledAllocationProfileAdjuster(0.25),
                        new FlaggedScheduledAllocationProfileAdjuster(flags, "scheduled-allocation-profile-default", -5.0),
                        new ScheduledAllocationProfileScoreOffsetAdjuster(1.78),
                        new MinimumScheduledAllocationProfileAdjuster(21.7))),
                new ArrayList<>(),
                2.2,
                61800.7);
    }
}
