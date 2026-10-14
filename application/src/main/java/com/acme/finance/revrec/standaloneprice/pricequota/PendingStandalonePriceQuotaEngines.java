package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingStandalonePriceQuotaEngines {
    private PendingStandalonePriceQuotaEngines() {}

    public static PendingStandalonePriceQuotaEngine defaultPendingStandalonePriceQuotaEngine() {
        return new PendingStandalonePriceQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingStandalonePriceQuotaAdjuster(0.05),
                        new MinimumPendingStandalonePriceQuotaAdjuster(47.5),
                        new PendingStandalonePriceQuotaDiscountOffsetAdjuster(0.43),
                        new TieredPendingStandalonePriceQuotaAdjuster(
                                new ArrayList<>(List.of(3588.0, 5035.0, 5618.0, 8682.0)),
                                new ArrayList<>(List.of(0.8, 1.1, 0.83, 0.95))),
                        new SegmentPendingStandalonePriceQuotaAdjuster(
                                new HashMap<>(Map.of("north", 0.89, "west", 1.29, "retail", 0.98))),
                        new CapPendingStandalonePriceQuotaAdjuster(24186.0))),
                new ArrayList<>(),
                3.7,
                87067.5);
    }
}
