package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationManifestEngines {
    private ReconciliationManifestEngines() {}

    public static ReconciliationManifestEngine defaultReconciliationManifestEngine() {
        return new ReconciliationManifestEngine(
                new ArrayList<>(List.of(
                        new TitleReconciliationManifestAdjuster(
                                new HashMap<>(Map.of("west", 1.17, "east", 0.71, "north", 1.16))),
                        new PercentReconciliationManifestAdjuster(20.6),
                        new CapReconciliationManifestAdjuster(17847.0))),
                new ArrayList<>(),
                2.9,
                24639.2);
    }
}
