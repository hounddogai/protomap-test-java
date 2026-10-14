package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredConsolidationExceptionEngines {
    private TieredConsolidationExceptionEngines() {}

    public static TieredConsolidationExceptionEngine defaultTieredConsolidationExceptionEngine() {
        return new TieredConsolidationExceptionEngine(
                new ArrayList<>(List.of(
                        new CapTieredConsolidationExceptionAdjuster(43402.0),
                        new ChannelTieredConsolidationExceptionAdjuster(new HashMap<>(Map.of("south", 1.32, "retail", 1.24))),
                        new TieredTieredConsolidationExceptionAdjuster(
                                new ArrayList<>(List.of(2605.0, 4591.0)),
                                new ArrayList<>(List.of(0.86, 0.98))),
                        new RoundingTieredConsolidationExceptionAdjuster(0.1))),
                new ArrayList<>(),
                3.0,
                8115.7);
    }
}
