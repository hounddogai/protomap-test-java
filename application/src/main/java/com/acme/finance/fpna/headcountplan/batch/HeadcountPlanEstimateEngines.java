package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanEstimateEngines {
    private HeadcountPlanEstimateEngines() {}

    public static HeadcountPlanEstimateEngine defaultHeadcountPlanEstimateEngine() {
        return new HeadcountPlanEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingHeadcountPlanEstimateAdjuster(5.0),
                        new HeadcountPlanEstimateBookingDateOffsetAdjuster(1.76),
                        new ChannelHeadcountPlanEstimateAdjuster(new HashMap<>(Map.of("east", 1.32))),
                        new CapHeadcountPlanEstimateAdjuster(13143.0),
                        new PercentHeadcountPlanEstimateAdjuster(-10.5),
                        new TieredHeadcountPlanEstimateAdjuster(
                                new ArrayList<>(List.of(220.0, 2241.0)),
                                new ArrayList<>(List.of(0.86, 1.18))))),
                new ArrayList<>(),
                2.6,
                83552.5);
    }
}
