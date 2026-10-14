package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalCashPositionBundleEngines {
    private RegionalCashPositionBundleEngines() {}

    public static RegionalCashPositionBundleEngine defaultRegionalCashPositionBundleEngine() {
        return new RegionalCashPositionBundleEngine(
                new ArrayList<>(List.of(
                        new RegionalCashPositionBundleAttemptsOffsetAdjuster(0.41),
                        new RoundingRegionalCashPositionBundleAdjuster(0.05),
                        new CapRegionalCashPositionBundleAdjuster(18213.0),
                        new UnitRegionalCashPositionBundleAdjuster(new HashMap<>(Map.of("central", 0.96))),
                        new PercentRegionalCashPositionBundleAdjuster(-6.0))),
                new ArrayList<>(),
                0.0,
                45613.3);
    }
}
