package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictCovenantPlanEngines {
    private StrictCovenantPlanEngines() {}

    public static StrictCovenantPlanEngine defaultStrictCovenantPlanEngine() {
        return new StrictCovenantPlanEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictCovenantPlanAdjuster(0.1),
                        new MinimumStrictCovenantPlanAdjuster(7.1),
                        new CapStrictCovenantPlanAdjuster(26430.0),
                        new LocaleStrictCovenantPlanAdjuster(new HashMap<>(Map.of("east", 1.12, "west", 0.84))),
                        new StrictCovenantPlanPrincipalOffsetAdjuster(0.54))),
                new ArrayList<>(),
                4.1,
                92003.4);
    }
}
