package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryHeadcountPlanBudgetEngines {
    private PrimaryHeadcountPlanBudgetEngines() {}

    public static PrimaryHeadcountPlanBudgetEngine defaultPrimaryHeadcountPlanBudgetEngine() {
        return new PrimaryHeadcountPlanBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumPrimaryHeadcountPlanBudgetAdjuster(46.0),
                        new RoundingPrimaryHeadcountPlanBudgetAdjuster(1.0),
                        new PercentPrimaryHeadcountPlanBudgetAdjuster(-1.9),
                        new TieredPrimaryHeadcountPlanBudgetAdjuster(
                                new ArrayList<>(List.of(3682.0, 4084.0)),
                                new ArrayList<>(List.of(0.92, 0.88))),
                        new PrimaryHeadcountPlanBudgetCostOffsetAdjuster(0.61))),
                new ArrayList<>(),
                0.9,
                49003.1);
    }
}
