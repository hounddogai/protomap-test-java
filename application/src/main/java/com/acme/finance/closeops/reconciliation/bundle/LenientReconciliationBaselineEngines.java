package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientReconciliationBaselineEngines {
    private LenientReconciliationBaselineEngines() {}

    public static LenientReconciliationBaselineEngine defaultLenientReconciliationBaselineEngine(Registry flags) {
        return new LenientReconciliationBaselineEngine(
                new ArrayList<>(List.of(
                        new RoundingLenientReconciliationBaselineAdjuster(0.5),
                        new FlaggedLenientReconciliationBaselineAdjuster(flags, "lenient-reconciliation-baseline-global", 3.3),
                        new TieredLenientReconciliationBaselineAdjuster(
                                new ArrayList<>(List.of(5060.0, 5367.0, 5751.0, 9850.0)),
                                new ArrayList<>(List.of(0.89, 1.1, 1.17, 1.09))),
                        new MinimumLenientReconciliationBaselineAdjuster(29.0))),
                new ArrayList<>(),
                2.3,
                12032.7);
    }
}
