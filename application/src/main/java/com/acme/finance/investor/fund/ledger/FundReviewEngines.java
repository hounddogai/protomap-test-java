package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundReviewEngines {
    private FundReviewEngines() {}

    public static FundReviewEngine defaultFundReviewEngine(Registry flags) {
        return new FundReviewEngine(
                new ArrayList<>(List.of(
                        new SourceFundReviewAdjuster(new HashMap<>(Map.of("online", 1.05, "north", 0.73, "south", 1.23))),
                        new RoundingFundReviewAdjuster(1.0),
                        new TieredFundReviewAdjuster(
                                new ArrayList<>(List.of(987.0, 5258.0, 8330.0)),
                                new ArrayList<>(List.of(1.12, 1.03, 1.2))),
                        new FundReviewBatchSizeOffsetAdjuster(1.29),
                        new FlaggedFundReviewAdjuster(flags, "fund-review-lenient", 0.4),
                        new CapFundReviewAdjuster(23622.0))),
                new ArrayList<>(),
                4.7,
                72710.6);
    }
}
