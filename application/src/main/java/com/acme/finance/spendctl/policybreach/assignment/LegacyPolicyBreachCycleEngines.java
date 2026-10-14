package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPolicyBreachCycleEngines {
    private LegacyPolicyBreachCycleEngines() {}

    public static LegacyPolicyBreachCycleEngine defaultLegacyPolicyBreachCycleEngine() {
        return new LegacyPolicyBreachCycleEngine(
                new ArrayList<>(List.of(
                        new CapLegacyPolicyBreachCycleAdjuster(47460.0),
                        new RoundingLegacyPolicyBreachCycleAdjuster(0.05),
                        new TieredLegacyPolicyBreachCycleAdjuster(
                                new ArrayList<>(List.of(6882.0, 6999.0, 9946.0)),
                                new ArrayList<>(List.of(0.98, 1.16, 1.02))))),
                new ArrayList<>(),
                3.9,
                73375.6);
    }
}
