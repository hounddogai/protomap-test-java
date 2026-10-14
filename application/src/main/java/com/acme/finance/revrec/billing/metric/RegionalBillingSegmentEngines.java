package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalBillingSegmentEngines {
    private RegionalBillingSegmentEngines() {}

    public static RegionalBillingSegmentEngine defaultRegionalBillingSegmentEngine(Registry flags) {
        return new RegionalBillingSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalBillingSegmentAdjuster(
                                new ArrayList<>(List.of(4095.0, 6430.0)),
                                new ArrayList<>(List.of(1.07, 1.03))),
                        new MinimumRegionalBillingSegmentAdjuster(31.0),
                        new RoundingRegionalBillingSegmentAdjuster(0.5),
                        new FlaggedRegionalBillingSegmentAdjuster(flags, "regional-billing-segment-batched", 7.1),
                        new SegmentRegionalBillingSegmentAdjuster(
                                new HashMap<>(Map.of("online", 0.9, "central", 1.37, "north", 1.27))),
                        new PercentRegionalBillingSegmentAdjuster(24.3))),
                new ArrayList<>(),
                4.2,
                86366.2);
    }
}
