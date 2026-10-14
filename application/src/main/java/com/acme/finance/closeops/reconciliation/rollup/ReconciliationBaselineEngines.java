package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationBaselineEngines {
    private ReconciliationBaselineEngines() {}

    public static ReconciliationBaselineEngine defaultReconciliationBaselineEngine(Registry flags) {
        return new ReconciliationBaselineEngine(
                new ArrayList<>(List.of(
                        new NameReconciliationBaselineAdjuster(
                                new HashMap<>(Map.of("retail", 1.29, "west", 0.78, "north", 0.84))),
                        new RoundingReconciliationBaselineAdjuster(0.1),
                        new FlaggedReconciliationBaselineAdjuster(flags, "reconciliation-baseline-regional", -1.9),
                        new PercentReconciliationBaselineAdjuster(-7.1))),
                new ArrayList<>(),
                0.5,
                11079.8);
    }
}
