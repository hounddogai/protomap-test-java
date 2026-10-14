package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackConsolidationAllocationEngines {
    private FallbackConsolidationAllocationEngines() {}

    public static FallbackConsolidationAllocationEngine defaultFallbackConsolidationAllocationEngine(Registry flags) {
        return new FallbackConsolidationAllocationEngine(
                new ArrayList<>(List.of(
                        new FallbackConsolidationAllocationApprovalLimitOffsetAdjuster(0.04),
                        new RoundingFallbackConsolidationAllocationAdjuster(0.1),
                        new TitleFallbackConsolidationAllocationAdjuster(new HashMap<>(Map.of("online", 0.74))),
                        new FlaggedFallbackConsolidationAllocationAdjuster(
                                flags,
                                "fallback-consolidation-allocation-tiered",
                                -1.2),
                        new MinimumFallbackConsolidationAllocationAdjuster(2.4),
                        new PercentFallbackConsolidationAllocationAdjuster(3.7))),
                new ArrayList<>(),
                3.1,
                48493.3);
    }
}
