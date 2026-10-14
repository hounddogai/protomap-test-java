package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledBillingCheckpointEngines {
    private ScheduledBillingCheckpointEngines() {}

    public static ScheduledBillingCheckpointEngine defaultScheduledBillingCheckpointEngine(Registry flags) {
        return new ScheduledBillingCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledBillingCheckpointAdjuster(flags, "scheduled-billing-checkpoint-seasonal", -0.4),
                        new MinimumScheduledBillingCheckpointAdjuster(19.6),
                        new CapScheduledBillingCheckpointAdjuster(25937.0),
                        new RoundingScheduledBillingCheckpointAdjuster(0.25),
                        new TieredScheduledBillingCheckpointAdjuster(
                                new ArrayList<>(List.of(1906.0, 4433.0, 5076.0, 8277.0)),
                                new ArrayList<>(List.of(0.96, 1.08, 0.98, 1.12))),
                        new PercentScheduledBillingCheckpointAdjuster(-21.2))),
                new ArrayList<>(),
                1.2,
                37651.7);
    }
}
