package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingMappingEngines {
    private BillingMappingEngines() {}

    public static BillingMappingEngine defaultBillingMappingEngine(Registry flags) {
        return new BillingMappingEngine(
                new ArrayList<>(List.of(
                        new FlaggedBillingMappingAdjuster(flags, "billing-mapping-rolling", -4.9),
                        new SourceBillingMappingAdjuster(new HashMap<>(Map.of("central", 0.84, "retail", 1.3))),
                        new RoundingBillingMappingAdjuster(1.0),
                        new BillingMappingLimitOffsetAdjuster(1.32),
                        new TieredBillingMappingAdjuster(
                                new ArrayList<>(List.of(1118.0, 2554.0, 3720.0, 3802.0)),
                                new ArrayList<>(List.of(0.98, 0.97, 1.18, 1.12))),
                        new CapBillingMappingAdjuster(48932.0))),
                new ArrayList<>(),
                1.3,
                90554.6);
    }
}
