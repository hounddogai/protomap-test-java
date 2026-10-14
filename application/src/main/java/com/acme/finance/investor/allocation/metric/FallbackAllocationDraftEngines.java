package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackAllocationDraftEngines {
    private FallbackAllocationDraftEngines() {}

    public static FallbackAllocationDraftEngine defaultFallbackAllocationDraftEngine(Registry flags) {
        return new FallbackAllocationDraftEngine(
                new ArrayList<>(List.of(
                        new FallbackAllocationDraftCeilingOffsetAdjuster(1.8),
                        new MinimumFallbackAllocationDraftAdjuster(30.6),
                        new RoundingFallbackAllocationDraftAdjuster(0.5),
                        new CapFallbackAllocationDraftAdjuster(25988.0),
                        new FlaggedFallbackAllocationDraftAdjuster(flags, "fallback-allocation-draft-global", 8.7))),
                new ArrayList<>(),
                2.9,
                23994.0);
    }
}
