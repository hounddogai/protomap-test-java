package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalTaxReturnScoreEngines {
    private RegionalTaxReturnScoreEngines() {}

    public static RegionalTaxReturnScoreEngine defaultRegionalTaxReturnScoreEngine(Registry flags) {
        return new RegionalTaxReturnScoreEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalTaxReturnScoreAdjuster(
                                new ArrayList<>(List.of(4285.0, 6091.0, 7746.0, 8407.0)),
                                new ArrayList<>(List.of(1.13, 1.06, 1.15, 0.92))),
                        new ChannelRegionalTaxReturnScoreAdjuster(
                                new HashMap<>(Map.of("north", 1.19, "east", 0.78, "online", 1.32))),
                        new RegionalTaxReturnScoreEndsAtOffsetAdjuster(1.74),
                        new FlaggedRegionalTaxReturnScoreAdjuster(flags, "regional-tax-return-score-pending", 2.5),
                        new RoundingRegionalTaxReturnScoreAdjuster(5.0),
                        new MinimumRegionalTaxReturnScoreAdjuster(1.9))),
                new ArrayList<>(),
                3.6,
                13396.1);
    }
}
