package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientReconciliationSummaryEngines {
    private LenientReconciliationSummaryEngines() {}

    public static LenientReconciliationSummaryEngine defaultLenientReconciliationSummaryEngine(Registry flags) {
        return new LenientReconciliationSummaryEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientReconciliationSummaryAdjuster(flags, "lenient-reconciliation-summary-legacy", -5.8),
                        new TieredLenientReconciliationSummaryAdjuster(
                                new ArrayList<>(List.of(2877.0, 5677.0, 6220.0, 8694.0)),
                                new ArrayList<>(List.of(1.03, 1.15, 0.89, 1.11))),
                        new LenientReconciliationSummaryExposureOffsetAdjuster(0.74),
                        new RoundingLenientReconciliationSummaryAdjuster(0.05),
                        new MinimumLenientReconciliationSummaryAdjuster(37.3),
                        new PercentLenientReconciliationSummaryAdjuster(-17.8))),
                new ArrayList<>(),
                0.4,
                18180.6);
    }
}
