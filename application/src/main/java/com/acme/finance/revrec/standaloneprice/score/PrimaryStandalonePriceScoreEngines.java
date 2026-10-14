package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryStandalonePriceScoreEngines {
    private PrimaryStandalonePriceScoreEngines() {}

    public static PrimaryStandalonePriceScoreEngine defaultPrimaryStandalonePriceScoreEngine(Registry flags) {
        return new PrimaryStandalonePriceScoreEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryStandalonePriceScoreAdjuster(5667.0),
                        new FlaggedPrimaryStandalonePriceScoreAdjuster(flags, "primary-standalone-price-score-lenient", 8.9),
                        new TieredPrimaryStandalonePriceScoreAdjuster(
                                new ArrayList<>(List.of(4290.0, 4822.0, 7417.0, 7516.0)),
                                new ArrayList<>(List.of(0.98, 1.01, 1.14, 1.18))),
                        new LabelPrimaryStandalonePriceScoreAdjuster(new HashMap<>(Map.of("north", 1.12))),
                        new PercentPrimaryStandalonePriceScoreAdjuster(-9.7),
                        new MinimumPrimaryStandalonePriceScoreAdjuster(46.4))),
                new ArrayList<>(),
                4.1,
                65549.9);
    }
}
