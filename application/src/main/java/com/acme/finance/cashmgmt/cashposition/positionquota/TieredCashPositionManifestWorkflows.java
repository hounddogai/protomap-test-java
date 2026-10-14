package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredCashPositionManifestWorkflows {
    private TieredCashPositionManifestWorkflows() {}

    public static TieredCashPositionManifestService newTieredCashPositionManifestService(TieredCashPositionManifestStore store, Clock clock) {
        return new TieredCashPositionManifestService(
                store,
                TieredCashPositionManifestRules.defaultTieredCashPositionManifestValidator(),
                clock,
                new ArrayList<>(),
                TieredCashPositionManifestEngines.defaultTieredCashPositionManifestEngine());
    }
}
