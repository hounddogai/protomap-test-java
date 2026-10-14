package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRatingPlanEngines {
    private PrimaryRatingPlanEngines() {}

    public static PrimaryRatingPlanEngine defaultPrimaryRatingPlanEngine() {
        return new PrimaryRatingPlanEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryRatingPlanAdjuster(12130.0),
                        new PrimaryRatingPlanVersionOffsetAdjuster(0.48),
                        new PercentPrimaryRatingPlanAdjuster(13.2),
                        new RoundingPrimaryRatingPlanAdjuster(1.0))),
                new ArrayList<>(),
                4.9,
                38303.3);
    }
}
