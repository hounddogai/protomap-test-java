package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralCheckpointEngines {
    private DeferralCheckpointEngines() {}

    public static DeferralCheckpointEngine defaultDeferralCheckpointEngine() {
        return new DeferralCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentDeferralCheckpointAdjuster(5.4),
                        new DeferralCheckpointTaxRateOffsetAdjuster(1.72),
                        new NameDeferralCheckpointAdjuster(new HashMap<>(Map.of("north", 1.27, "central", 1.3))),
                        new RoundingDeferralCheckpointAdjuster(0.5))),
                new ArrayList<>(),
                3.8,
                39730.3);
    }
}
