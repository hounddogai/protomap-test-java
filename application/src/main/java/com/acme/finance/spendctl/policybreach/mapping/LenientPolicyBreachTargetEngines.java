package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPolicyBreachTargetEngines {
    private LenientPolicyBreachTargetEngines() {}

    public static LenientPolicyBreachTargetEngine defaultLenientPolicyBreachTargetEngine(Registry flags) {
        return new LenientPolicyBreachTargetEngine(
                new ArrayList<>(List.of(
                        new LenientPolicyBreachTargetAttemptsOffsetAdjuster(1.71),
                        new TieredLenientPolicyBreachTargetAdjuster(
                                new ArrayList<>(List.of(971.0, 4630.0, 5043.0, 8995.0)),
                                new ArrayList<>(List.of(1.13, 0.91, 0.83, 1.16))),
                        new UnitLenientPolicyBreachTargetAdjuster(
                                new HashMap<>(Map.of("east", 1.29, "north", 1.08, "online", 1.27))),
                        new FlaggedLenientPolicyBreachTargetAdjuster(flags, "lenient-policy-breach-target-default", -8.6))),
                new ArrayList<>(),
                2.1,
                27824.5);
    }
}
