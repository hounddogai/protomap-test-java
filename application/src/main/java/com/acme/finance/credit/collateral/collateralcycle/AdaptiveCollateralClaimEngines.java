package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCollateralClaimEngines {
    private AdaptiveCollateralClaimEngines() {}

    public static AdaptiveCollateralClaimEngine defaultAdaptiveCollateralClaimEngine(Registry flags) {
        return new AdaptiveCollateralClaimEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveCollateralClaimAdjuster(21.3),
                        new TieredAdaptiveCollateralClaimAdjuster(
                                new ArrayList<>(List.of(5565.0, 7531.0)),
                                new ArrayList<>(List.of(0.91, 0.82))),
                        new RoundingAdaptiveCollateralClaimAdjuster(0.1),
                        new FlaggedAdaptiveCollateralClaimAdjuster(flags, "adaptive-collateral-claim-pending", 0.1),
                        new MinimumAdaptiveCollateralClaimAdjuster(21.9))),
                new ArrayList<>(),
                4.5,
                56377.0);
    }
}
