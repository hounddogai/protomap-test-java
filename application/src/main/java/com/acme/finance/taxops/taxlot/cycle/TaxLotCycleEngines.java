package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotCycleEngines {
    private TaxLotCycleEngines() {}

    public static TaxLotCycleEngine defaultTaxLotCycleEngine() {
        return new TaxLotCycleEngine(
                new ArrayList<>(List.of(
                        new TitleTaxLotCycleAdjuster(new HashMap<>(Map.of("west", 1.28, "online", 0.82, "east", 0.94))),
                        new PercentTaxLotCycleAdjuster(-4.6),
                        new CapTaxLotCycleAdjuster(20392.0),
                        new MinimumTaxLotCycleAdjuster(48.2),
                        new TieredTaxLotCycleAdjuster(
                                new ArrayList<>(List.of(2753.0, 5296.0, 5873.0, 6631.0)),
                                new ArrayList<>(List.of(1.16, 0.82, 1.04, 1.1))))),
                new ArrayList<>(),
                0.3,
                68759.3);
    }
}
