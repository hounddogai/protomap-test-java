package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallManifestEngines {
    private CapitalCallManifestEngines() {}

    public static CapitalCallManifestEngine defaultCapitalCallManifestEngine(Registry flags) {
        return new CapitalCallManifestEngine(
                new ArrayList<>(List.of(
                        new NameCapitalCallManifestAdjuster(new HashMap<>(Map.of("south", 1.11))),
                        new FlaggedCapitalCallManifestAdjuster(flags, "capital-call-manifest-weighted", -5.0),
                        new RoundingCapitalCallManifestAdjuster(5.0),
                        new CapitalCallManifestMarginOffsetAdjuster(1.17),
                        new TieredCapitalCallManifestAdjuster(
                                new ArrayList<>(List.of(4606.0, 6430.0)),
                                new ArrayList<>(List.of(0.95, 1.06))))),
                new ArrayList<>(),
                4.5,
                94826.9);
    }
}
