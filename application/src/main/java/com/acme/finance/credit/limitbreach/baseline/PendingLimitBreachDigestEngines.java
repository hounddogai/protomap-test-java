package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PendingLimitBreachDigestEngines {
    private PendingLimitBreachDigestEngines() {}

    public static PendingLimitBreachDigestEngine defaultPendingLimitBreachDigestEngine() {
        return new PendingLimitBreachDigestEngine(
                new ArrayList<>(List.of(
                        new PendingLimitBreachDigestCostOffsetAdjuster(1.73),
                        new TieredPendingLimitBreachDigestAdjuster(
                                new ArrayList<>(List.of(2691.0, 3437.0)),
                                new ArrayList<>(List.of(1.2, 1.16))),
                        new PercentPendingLimitBreachDigestAdjuster(5.8),
                        new RoundingPendingLimitBreachDigestAdjuster(0.05),
                        new MinimumPendingLimitBreachDigestAdjuster(11.3))),
                new ArrayList<>(),
                0.4,
                97936.8);
    }
}
