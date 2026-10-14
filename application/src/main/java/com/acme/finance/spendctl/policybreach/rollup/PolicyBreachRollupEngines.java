package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachRollupEngines {
    private PolicyBreachRollupEngines() {}

    public static PolicyBreachRollupEngine defaultPolicyBreachRollupEngine(Registry flags) {
        return new PolicyBreachRollupEngine(
                new ArrayList<>(List.of(
                        new MinimumPolicyBreachRollupAdjuster(48.3),
                        new PercentPolicyBreachRollupAdjuster(22.1),
                        new FlaggedPolicyBreachRollupAdjuster(flags, "policy-breach-rollup-global", -3.1),
                        new TieredPolicyBreachRollupAdjuster(
                                new ArrayList<>(List.of(2961.0, 7150.0, 8432.0, 9794.0)),
                                new ArrayList<>(List.of(0.87, 0.84, 0.91, 0.94))),
                        new RoundingPolicyBreachRollupAdjuster(0.25),
                        new CapPolicyBreachRollupAdjuster(18761.0))),
                new ArrayList<>(),
                2.4,
                5507.4);
    }
}
