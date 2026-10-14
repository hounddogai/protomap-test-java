package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnCheckpointEngines {
    private TaxReturnCheckpointEngines() {}

    public static TaxReturnCheckpointEngine defaultTaxReturnCheckpointEngine() {
        return new TaxReturnCheckpointEngine(
                new ArrayList<>(List.of(
                        new SegmentTaxReturnCheckpointAdjuster(new HashMap<>(Map.of("online", 1.15, "south", 0.91))),
                        new TaxReturnCheckpointDurationMinutesOffsetAdjuster(1.1),
                        new MinimumTaxReturnCheckpointAdjuster(1.8),
                        new TieredTaxReturnCheckpointAdjuster(
                                new ArrayList<>(List.of(2734.0, 3618.0, 8913.0)),
                                new ArrayList<>(List.of(0.96, 0.87, 0.82))),
                        new RoundingTaxReturnCheckpointAdjuster(0.05),
                        new CapTaxReturnCheckpointAdjuster(21276.0))),
                new ArrayList<>(),
                4.3,
                93717.3);
    }
}
