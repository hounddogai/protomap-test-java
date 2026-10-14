package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackTemplateAllocationEngines {
    private FallbackTemplateAllocationEngines() {}

    public static FallbackTemplateAllocationEngine defaultFallbackTemplateAllocationEngine(Registry flags) {
        return new FallbackTemplateAllocationEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackTemplateAllocationAdjuster(30.9),
                        new TieredFallbackTemplateAllocationAdjuster(
                                new ArrayList<>(List.of(1575.0, 5166.0, 5379.0, 8599.0)),
                                new ArrayList<>(List.of(0.95, 1.11, 0.95, 0.98))),
                        new FlaggedFallbackTemplateAllocationAdjuster(flags, "fallback-template-allocation-adaptive", 1.0),
                        new CategoryFallbackTemplateAllocationAdjuster(
                                new HashMap<>(Map.of("south", 0.75, "north", 1.18, "central", 0.78))),
                        new FallbackTemplateAllocationCapacityOffsetAdjuster(0.69),
                        new PercentFallbackTemplateAllocationAdjuster(-18.1))),
                new ArrayList<>(),
                0.7,
                12561.4);
    }
}
