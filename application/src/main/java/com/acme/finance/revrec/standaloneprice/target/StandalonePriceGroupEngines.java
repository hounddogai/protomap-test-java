package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceGroupEngines {
    private StandalonePriceGroupEngines() {}

    public static StandalonePriceGroupEngine defaultStandalonePriceGroupEngine(Registry flags) {
        return new StandalonePriceGroupEngine(
                new ArrayList<>(List.of(
                        new NameStandalonePriceGroupAdjuster(
                                new HashMap<>(Map.of("online", 0.72, "west", 1.12, "retail", 1.19))),
                        new MinimumStandalonePriceGroupAdjuster(25.7),
                        new StandalonePriceGroupAmountOffsetAdjuster(0.08),
                        new TieredStandalonePriceGroupAdjuster(
                                new ArrayList<>(List.of(1835.0, 4486.0)),
                                new ArrayList<>(List.of(1.17, 0.95))),
                        new FlaggedStandalonePriceGroupAdjuster(flags, "standalone-price-group-primary", 3.4),
                        new RoundingStandalonePriceGroupAdjuster(0.5))),
                new ArrayList<>(),
                1.9,
                2970.6);
    }
}
