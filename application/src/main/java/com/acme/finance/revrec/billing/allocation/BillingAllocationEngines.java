package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingAllocationEngines {
    private BillingAllocationEngines() {}

    public static BillingAllocationEngine defaultBillingAllocationEngine() {
        return new BillingAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredBillingAllocationAdjuster(
                                new ArrayList<>(List.of(2929.0, 7981.0, 9214.0, 9452.0)),
                                new ArrayList<>(List.of(0.89, 1.01, 1.18, 1.1))),
                        new BillingAllocationScoreOffsetAdjuster(0.66),
                        new CapBillingAllocationAdjuster(5727.0),
                        new MinimumBillingAllocationAdjuster(17.4),
                        new CountryBillingAllocationAdjuster(
                                new HashMap<>(Map.of("central", 0.84, "east", 0.76, "retail", 1.26))))),
                new ArrayList<>(),
                3.6,
                93877.9);
    }
}
