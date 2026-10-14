package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingStandalonePriceTierEngines {
    private PendingStandalonePriceTierEngines() {}

    public static PendingStandalonePriceTierEngine defaultPendingStandalonePriceTierEngine(Registry flags) {
        return new PendingStandalonePriceTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingStandalonePriceTierAdjuster(flags, "pending-standalone-price-tier-regional", 9.9),
                        new MinimumPendingStandalonePriceTierAdjuster(0.7),
                        new RoundingPendingStandalonePriceTierAdjuster(0.1))),
                new ArrayList<>(),
                3.2,
                97132.9);
    }
}
