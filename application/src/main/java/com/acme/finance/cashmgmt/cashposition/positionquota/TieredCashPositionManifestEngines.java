package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCashPositionManifestEngines {
    private TieredCashPositionManifestEngines() {}

    public static TieredCashPositionManifestEngine defaultTieredCashPositionManifestEngine() {
        return new TieredCashPositionManifestEngine(
                new ArrayList<>(List.of(
                        new LabelTieredCashPositionManifestAdjuster(
                                new HashMap<>(Map.of("retail", 0.8, "online", 1.07, "south", 1.0))),
                        new RoundingTieredCashPositionManifestAdjuster(5.0),
                        new TieredCashPositionManifestFxRateOffsetAdjuster(0.8),
                        new PercentTieredCashPositionManifestAdjuster(2.6),
                        new CapTieredCashPositionManifestAdjuster(46124.0))),
                new ArrayList<>(),
                3.8,
                35069.5);
    }
}
