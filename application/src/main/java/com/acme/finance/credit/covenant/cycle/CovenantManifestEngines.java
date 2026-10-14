package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantManifestEngines {
    private CovenantManifestEngines() {}

    public static CovenantManifestEngine defaultCovenantManifestEngine() {
        return new CovenantManifestEngine(
                new ArrayList<>(List.of(
                        new RoundingCovenantManifestAdjuster(5.0),
                        new PercentCovenantManifestAdjuster(21.6),
                        new NameCovenantManifestAdjuster(new HashMap<>(Map.of("retail", 1.2))))),
                new ArrayList<>(),
                0.4,
                80850.9);
    }
}
