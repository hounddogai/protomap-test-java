package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackEliminationExceptionEngines {
    private FallbackEliminationExceptionEngines() {}

    public static FallbackEliminationExceptionEngine defaultFallbackEliminationExceptionEngine() {
        return new FallbackEliminationExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackEliminationExceptionAdjuster(45.5),
                        new PercentFallbackEliminationExceptionAdjuster(23.0),
                        new RoundingFallbackEliminationExceptionAdjuster(0.05),
                        new ChannelFallbackEliminationExceptionAdjuster(
                                new HashMap<>(Map.of("west", 1.17, "central", 0.83, "north", 1.24))),
                        new CapFallbackEliminationExceptionAdjuster(16461.0))),
                new ArrayList<>(),
                0.5,
                46510.8);
    }
}
