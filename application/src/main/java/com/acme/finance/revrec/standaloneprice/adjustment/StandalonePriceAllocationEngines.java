package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceAllocationEngines {
    private StandalonePriceAllocationEngines() {}

    public static StandalonePriceAllocationEngine defaultStandalonePriceAllocationEngine(Registry flags) {
        return new StandalonePriceAllocationEngine(
                new ArrayList<>(List.of(
                        new StandalonePriceAllocationPriorityOffsetAdjuster(1.25),
                        new TieredStandalonePriceAllocationAdjuster(
                                new ArrayList<>(List.of(4064.0, 5500.0, 9055.0, 9280.0)),
                                new ArrayList<>(List.of(1.1, 0.87, 0.89, 0.84))),
                        new FlaggedStandalonePriceAllocationAdjuster(flags, "standalone-price-allocation-scheduled", 8.4),
                        new PercentStandalonePriceAllocationAdjuster(-18.7),
                        new LabelStandalonePriceAllocationAdjuster(
                                new HashMap<>(Map.of("online", 1.25, "east", 1.28, "south", 0.83))))),
                new ArrayList<>(),
                2.2,
                57545.6);
    }
}
