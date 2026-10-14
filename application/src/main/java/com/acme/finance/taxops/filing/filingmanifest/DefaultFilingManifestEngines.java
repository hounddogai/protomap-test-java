package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultFilingManifestEngines {
    private DefaultFilingManifestEngines() {}

    public static DefaultFilingManifestEngine defaultDefaultFilingManifestEngine() {
        return new DefaultFilingManifestEngine(
                new ArrayList<>(List.of(
                        new DefaultFilingManifestRateOffsetAdjuster(1.56),
                        new RoundingDefaultFilingManifestAdjuster(5.0),
                        new CapDefaultFilingManifestAdjuster(20139.0),
                        new UnitDefaultFilingManifestAdjuster(
                                new HashMap<>(Map.of("west", 1.14, "retail", 1.38, "south", 0.74))),
                        new PercentDefaultFilingManifestAdjuster(10.9),
                        new TieredDefaultFilingManifestAdjuster(
                                new ArrayList<>(List.of(2375.0, 2582.0, 8971.0)),
                                new ArrayList<>(List.of(0.87, 0.93, 0.87))))),
                new ArrayList<>(),
                2.2,
                1623.0);
    }
}
