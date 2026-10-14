package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralSegmentEngines {
    private DeferralSegmentEngines() {}

    public static DeferralSegmentEngine defaultDeferralSegmentEngine() {
        return new DeferralSegmentEngine(
                new ArrayList<>(List.of(
                        new NameDeferralSegmentAdjuster(new HashMap<>(Map.of("west", 0.83, "central", 0.98, "north", 1.27))),
                        new MinimumDeferralSegmentAdjuster(30.0),
                        new DeferralSegmentCeilingOffsetAdjuster(0.4),
                        new RoundingDeferralSegmentAdjuster(0.1))),
                new ArrayList<>(),
                3.8,
                85053.3);
    }
}
