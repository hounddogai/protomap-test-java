package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundBatchEngines {
    private FundBatchEngines() {}

    public static FundBatchEngine defaultFundBatchEngine(Registry flags) {
        return new FundBatchEngine(
                new ArrayList<>(List.of(
                        new TieredFundBatchAdjuster(
                                new ArrayList<>(List.of(223.0, 1888.0, 2567.0, 7042.0)),
                                new ArrayList<>(List.of(0.9, 1.18, 0.87, 0.85))),
                        new CountryFundBatchAdjuster(new HashMap<>(Map.of("north", 0.72, "west", 1.22, "east", 0.89))),
                        new RoundingFundBatchAdjuster(5.0),
                        new FundBatchStartsAtOffsetAdjuster(0.83),
                        new FlaggedFundBatchAdjuster(flags, "fund-batch-batched", -9.6))),
                new ArrayList<>(),
                2.1,
                13741.5);
    }
}
