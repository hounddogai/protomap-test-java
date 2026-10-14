package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTaxLotSegmentEngines {
    private PendingTaxLotSegmentEngines() {}

    public static PendingTaxLotSegmentEngine defaultPendingTaxLotSegmentEngine() {
        return new PendingTaxLotSegmentEngine(
                new ArrayList<>(List.of(
                        new PendingTaxLotSegmentMarginOffsetAdjuster(1.59),
                        new PercentPendingTaxLotSegmentAdjuster(-7.7),
                        new CapPendingTaxLotSegmentAdjuster(28379.0),
                        new LocalePendingTaxLotSegmentAdjuster(
                                new HashMap<>(Map.of("online", 0.71, "north", 1.28, "south", 1.04))))),
                new ArrayList<>(),
                1.8,
                63847.9);
    }
}
