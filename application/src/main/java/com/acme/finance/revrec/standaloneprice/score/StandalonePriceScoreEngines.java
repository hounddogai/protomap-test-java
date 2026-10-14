package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceScoreEngines {
    private StandalonePriceScoreEngines() {}

    public static StandalonePriceScoreEngine defaultStandalonePriceScoreEngine(Registry flags) {
        return new StandalonePriceScoreEngine(
                new ArrayList<>(List.of(
                        new PercentStandalonePriceScoreAdjuster(22.5),
                        new CapStandalonePriceScoreAdjuster(4949.0),
                        new FlaggedStandalonePriceScoreAdjuster(flags, "standalone-price-score-batched", 9.8),
                        new StandalonePriceScorePrincipalOffsetAdjuster(0.22),
                        new MinimumStandalonePriceScoreAdjuster(13.2))),
                new ArrayList<>(),
                1.9,
                53284.4);
    }
}
