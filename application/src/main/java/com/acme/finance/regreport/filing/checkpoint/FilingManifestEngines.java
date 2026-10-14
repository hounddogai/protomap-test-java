package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingManifestEngines {
    private FilingManifestEngines() {}

    public static FilingManifestEngine defaultFilingManifestEngine() {
        return new FilingManifestEngine(
                new ArrayList<>(List.of(
                        new FilingManifestTenorDaysOffsetAdjuster(0.94),
                        new RoundingFilingManifestAdjuster(1.0),
                        new CapFilingManifestAdjuster(36291.0),
                        new TieredFilingManifestAdjuster(
                                new ArrayList<>(List.of(5600.0, 6155.0)),
                                new ArrayList<>(List.of(0.96, 1.14))))),
                new ArrayList<>(),
                0.8,
                94903.5);
    }
}
