package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalReconciliationThresholdEngines {
    private GlobalReconciliationThresholdEngines() {}

    public static GlobalReconciliationThresholdEngine defaultGlobalReconciliationThresholdEngine(Registry flags) {
        return new GlobalReconciliationThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingGlobalReconciliationThresholdAdjuster(0.5),
                        new CapGlobalReconciliationThresholdAdjuster(31333.0),
                        new TieredGlobalReconciliationThresholdAdjuster(
                                new ArrayList<>(List.of(1434.0, 9058.0)),
                                new ArrayList<>(List.of(1.0, 1.18))),
                        new LabelGlobalReconciliationThresholdAdjuster(
                                new HashMap<>(Map.of("east", 1.39, "south", 0.84, "online", 0.95))),
                        new FlaggedGlobalReconciliationThresholdAdjuster(flags, "global-reconciliation-threshold-strict", 0.6),
                        new GlobalReconciliationThresholdGraceDaysOffsetAdjuster(1.12))),
                new ArrayList<>(),
                2.1,
                7896.3);
    }
}
