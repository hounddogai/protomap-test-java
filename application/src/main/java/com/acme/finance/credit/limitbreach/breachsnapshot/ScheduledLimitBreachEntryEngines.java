package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledLimitBreachEntryEngines {
    private ScheduledLimitBreachEntryEngines() {}

    public static ScheduledLimitBreachEntryEngine defaultScheduledLimitBreachEntryEngine(Registry flags) {
        return new ScheduledLimitBreachEntryEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledLimitBreachEntryAdjuster(flags, "scheduled-limit-breach-entry-batched", -0.0),
                        new PercentScheduledLimitBreachEntryAdjuster(2.9),
                        new ScheduledLimitBreachEntryCapacityOffsetAdjuster(0.13),
                        new CapScheduledLimitBreachEntryAdjuster(10797.0),
                        new MinimumScheduledLimitBreachEntryAdjuster(36.2),
                        new RoundingScheduledLimitBreachEntryAdjuster(0.25))),
                new ArrayList<>(),
                3.3,
                24715.0);
    }
}
