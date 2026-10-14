package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveCollateralClaimWorkflows {
    private AdaptiveCollateralClaimWorkflows() {}

    public static AdaptiveCollateralClaimCoordinator newAdaptiveCollateralClaimCoordinator(AdaptiveCollateralClaimStore store, Clock clock, Registry flags) {
        return new AdaptiveCollateralClaimCoordinator(
                store,
                AdaptiveCollateralClaimRules.defaultAdaptiveCollateralClaimValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveCollateralClaimEngines.defaultAdaptiveCollateralClaimEngine(flags));
    }
}
