package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedCollateralManifestWorkflows {
    private CappedCollateralManifestWorkflows() {}

    public static CappedCollateralManifestService newCappedCollateralManifestService(CappedCollateralManifestStore store, Clock clock) {
        return new CappedCollateralManifestService(
                store,
                CappedCollateralManifestRules.defaultCappedCollateralManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
