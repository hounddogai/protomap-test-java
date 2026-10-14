package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralManifestWorkflows {
    private CollateralManifestWorkflows() {}

    public static CollateralManifestService newCollateralManifestService(CollateralManifestStore store, Clock clock, Registry flags) {
        return new CollateralManifestService(
                store,
                CollateralManifestRules.defaultCollateralManifestValidator(),
                clock,
                new ArrayList<>(),
                CollateralManifestEngines.defaultCollateralManifestEngine(flags));
    }
}
