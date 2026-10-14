package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCashPositionManifestEngines {
    private PrimaryCashPositionManifestEngines() {}

    public static PrimaryCashPositionManifestEngine defaultPrimaryCashPositionManifestEngine() {
        return new PrimaryCashPositionManifestEngine(
                new ArrayList<>(List.of(
                        new PrimaryCashPositionManifestAttemptsOffsetAdjuster(1.35),
                        new RoundingPrimaryCashPositionManifestAdjuster(0.5),
                        new PercentPrimaryCashPositionManifestAdjuster(6.7))),
                new ArrayList<>(),
                3.3,
                10441.7);
    }
}
