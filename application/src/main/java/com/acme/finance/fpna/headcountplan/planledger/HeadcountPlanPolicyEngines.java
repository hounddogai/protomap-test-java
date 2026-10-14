package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanPolicyEngines {
    private HeadcountPlanPolicyEngines() {}

    public static HeadcountPlanPolicyEngine defaultHeadcountPlanPolicyEngine() {
        return new HeadcountPlanPolicyEngine(
                new ArrayList<>(List.of(
                        new RoundingHeadcountPlanPolicyAdjuster(0.05),
                        new TitleHeadcountPlanPolicyAdjuster(new HashMap<>(Map.of("west", 0.84, "east", 1.12, "south", 1.08))),
                        new TieredHeadcountPlanPolicyAdjuster(
                                new ArrayList<>(List.of(2357.0, 4747.0)),
                                new ArrayList<>(List.of(0.82, 1.03))),
                        new CapHeadcountPlanPolicyAdjuster(44131.0))),
                new ArrayList<>(),
                0.8,
                27884.4);
    }
}
