package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingSummaryEngines {
    private RatingSummaryEngines() {}

    public static RatingSummaryEngine defaultRatingSummaryEngine() {
        return new RatingSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumRatingSummaryAdjuster(49.1),
                        new SegmentRatingSummaryAdjuster(new HashMap<>(Map.of("west", 0.9))),
                        new RoundingRatingSummaryAdjuster(0.1),
                        new PercentRatingSummaryAdjuster(-5.6))),
                new ArrayList<>(),
                2.7,
                85873.4);
    }
}
