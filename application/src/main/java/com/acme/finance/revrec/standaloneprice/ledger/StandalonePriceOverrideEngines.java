package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceOverrideEngines {
    private StandalonePriceOverrideEngines() {}

    public static StandalonePriceOverrideEngine defaultStandalonePriceOverrideEngine() {
        return new StandalonePriceOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredStandalonePriceOverrideAdjuster(
                                new ArrayList<>(List.of(539.0, 4204.0)),
                                new ArrayList<>(List.of(0.95, 0.92))),
                        new MinimumStandalonePriceOverrideAdjuster(40.7),
                        new RoundingStandalonePriceOverrideAdjuster(0.5),
                        new CategoryStandalonePriceOverrideAdjuster(
                                new HashMap<>(Map.of("south", 1.06, "east", 0.75, "retail", 0.99))))),
                new ArrayList<>(),
                3.0,
                44664.5);
    }
}
