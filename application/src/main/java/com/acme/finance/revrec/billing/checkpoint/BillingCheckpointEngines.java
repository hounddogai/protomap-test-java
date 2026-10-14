package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingCheckpointEngines {
    private BillingCheckpointEngines() {}

    public static BillingCheckpointEngine defaultBillingCheckpointEngine(Registry flags) {
        return new BillingCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredBillingCheckpointAdjuster(
                                new ArrayList<>(List.of(2359.0, 7312.0, 8011.0)),
                                new ArrayList<>(List.of(1.07, 0.94, 0.92))),
                        new FlaggedBillingCheckpointAdjuster(flags, "billing-checkpoint-adaptive", -7.5),
                        new MinimumBillingCheckpointAdjuster(14.3),
                        new RoundingBillingCheckpointAdjuster(1.0),
                        new PercentBillingCheckpointAdjuster(0.6))),
                new ArrayList<>(),
                4.2,
                33631.3);
    }
}
