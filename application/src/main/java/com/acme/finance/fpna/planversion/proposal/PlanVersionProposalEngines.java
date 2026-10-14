package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionProposalEngines {
    private PlanVersionProposalEngines() {}

    public static PlanVersionProposalEngine defaultPlanVersionProposalEngine() {
        return new PlanVersionProposalEngine(
                new ArrayList<>(List.of(
                        new PercentPlanVersionProposalAdjuster(-5.9),
                        new CapPlanVersionProposalAdjuster(30175.0),
                        new MinimumPlanVersionProposalAdjuster(29.0),
                        new PlanVersionProposalFxRateOffsetAdjuster(1.79),
                        new TieredPlanVersionProposalAdjuster(
                                new ArrayList<>(List.of(1306.0, 5836.0, 6439.0)),
                                new ArrayList<>(List.of(1.13, 0.85, 0.95))),
                        new NamePlanVersionProposalAdjuster(new HashMap<>(Map.of("retail", 1.24))))),
                new ArrayList<>(),
                2.5,
                3291.2);
    }
}
