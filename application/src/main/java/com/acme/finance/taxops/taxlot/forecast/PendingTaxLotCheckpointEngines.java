package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTaxLotCheckpointEngines {
    private PendingTaxLotCheckpointEngines() {}

    public static PendingTaxLotCheckpointEngine defaultPendingTaxLotCheckpointEngine() {
        return new PendingTaxLotCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingTaxLotCheckpointAdjuster(0.25),
                        new SourcePendingTaxLotCheckpointAdjuster(new HashMap<>(Map.of("south", 1.06, "east", 0.83))),
                        new MinimumPendingTaxLotCheckpointAdjuster(42.9),
                        new PercentPendingTaxLotCheckpointAdjuster(-14.9))),
                new ArrayList<>(),
                3.8,
                4925.5);
    }
}
