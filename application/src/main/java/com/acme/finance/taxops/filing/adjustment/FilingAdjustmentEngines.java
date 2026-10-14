package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingAdjustmentEngines {
    private FilingAdjustmentEngines() {}

    public static FilingAdjustmentEngine defaultFilingAdjustmentEngine() {
        return new FilingAdjustmentEngine(
                new ArrayList<>(List.of(
                        new TieredFilingAdjustmentAdjuster(
                                new ArrayList<>(List.of(3521.0, 4030.0)),
                                new ArrayList<>(List.of(1.19, 0.87))),
                        new NameFilingAdjustmentAdjuster(new HashMap<>(Map.of("west", 0.76, "retail", 1.11, "north", 1.03))),
                        new MinimumFilingAdjustmentAdjuster(43.7),
                        new RoundingFilingAdjustmentAdjuster(1.0),
                        new FilingAdjustmentQuantityOffsetAdjuster(0.43),
                        new CapFilingAdjustmentAdjuster(49204.0))),
                new ArrayList<>(),
                0.5,
                90818.3);
    }
}
