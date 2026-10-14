package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralPolicyEngines {
    private CollateralPolicyEngines() {}

    public static CollateralPolicyEngine defaultCollateralPolicyEngine(Registry flags) {
        return new CollateralPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralPolicyAdjuster(
                                new ArrayList<>(List.of(3370.0, 8896.0)),
                                new ArrayList<>(List.of(0.85, 1.15))),
                        new MinimumCollateralPolicyAdjuster(25.6),
                        new FlaggedCollateralPolicyAdjuster(flags, "collateral-policy-fallback", 1.7),
                        new RoundingCollateralPolicyAdjuster(5.0),
                        new CapCollateralPolicyAdjuster(23573.0),
                        new CollateralPolicyRetriesOffsetAdjuster(0.22))),
                new ArrayList<>(),
                0.8,
                27667.0);
    }
}
