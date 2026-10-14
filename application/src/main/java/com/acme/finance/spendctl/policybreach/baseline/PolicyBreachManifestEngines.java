package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachManifestEngines {
    private PolicyBreachManifestEngines() {}

    public static PolicyBreachManifestEngine defaultPolicyBreachManifestEngine(Registry flags) {
        return new PolicyBreachManifestEngine(
                new ArrayList<>(List.of(
                        new CapPolicyBreachManifestAdjuster(16096.0),
                        new PolicyBreachManifestTenorDaysOffsetAdjuster(0.38),
                        new FlaggedPolicyBreachManifestAdjuster(flags, "policy-breach-manifest-global", -6.5),
                        new MinimumPolicyBreachManifestAdjuster(43.4),
                        new PercentPolicyBreachManifestAdjuster(18.0),
                        new TieredPolicyBreachManifestAdjuster(
                                new ArrayList<>(List.of(1200.0, 3931.0, 7847.0, 8225.0)),
                                new ArrayList<>(List.of(0.99, 0.88, 1.06, 1.09))))),
                new ArrayList<>(),
                4.2,
                24921.3);
    }
}
