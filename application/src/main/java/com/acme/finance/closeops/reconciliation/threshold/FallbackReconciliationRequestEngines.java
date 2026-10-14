package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackReconciliationRequestEngines {
    private FallbackReconciliationRequestEngines() {}

    public static FallbackReconciliationRequestEngine defaultFallbackReconciliationRequestEngine(Registry flags) {
        return new FallbackReconciliationRequestEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackReconciliationRequestAdjuster(34.7),
                        new SourceFallbackReconciliationRequestAdjuster(
                                new HashMap<>(Map.of("west", 0.83, "online", 1.33, "east", 0.75))),
                        new RoundingFallbackReconciliationRequestAdjuster(1.0),
                        new FlaggedFallbackReconciliationRequestAdjuster(flags, "fallback-reconciliation-request-weighted", 2.6),
                        new PercentFallbackReconciliationRequestAdjuster(11.5),
                        new FallbackReconciliationRequestBatchSizeOffsetAdjuster(0.84))),
                new ArrayList<>(),
                1.5,
                89760.1);
    }
}
