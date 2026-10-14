package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionReviewEngines {
    private PlanVersionReviewEngines() {}

    public static PlanVersionReviewEngine defaultPlanVersionReviewEngine() {
        return new PlanVersionReviewEngine(
                new ArrayList<>(List.of(
                        new PlanVersionReviewExpiresAtOffsetAdjuster(0.85),
                        new ChannelPlanVersionReviewAdjuster(new HashMap<>(Map.of("east", 1.2, "retail", 1.38))),
                        new MinimumPlanVersionReviewAdjuster(42.3))),
                new ArrayList<>(),
                4.2,
                41568.6);
    }
}
