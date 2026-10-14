package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceDraftEngines {
    private StandalonePriceDraftEngines() {}

    public static StandalonePriceDraftEngine defaultStandalonePriceDraftEngine(Registry flags) {
        return new StandalonePriceDraftEngine(
                new ArrayList<>(List.of(
                        new CountryStandalonePriceDraftAdjuster(new HashMap<>(Map.of("online", 0.8))),
                        new StandalonePriceDraftBatchSizeOffsetAdjuster(1.07),
                        new MinimumStandalonePriceDraftAdjuster(22.5),
                        new FlaggedStandalonePriceDraftAdjuster(flags, "standalone-price-draft-tiered", -3.6),
                        new TieredStandalonePriceDraftAdjuster(
                                new ArrayList<>(List.of(3042.0, 6117.0)),
                                new ArrayList<>(List.of(1.05, 1.19))),
                        new PercentStandalonePriceDraftAdjuster(-24.8))),
                new ArrayList<>(),
                1.6,
                16536.7);
    }
}
