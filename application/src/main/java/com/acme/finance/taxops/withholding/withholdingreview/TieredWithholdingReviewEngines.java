package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredWithholdingReviewEngines {
    private TieredWithholdingReviewEngines() {}

    public static TieredWithholdingReviewEngine defaultTieredWithholdingReviewEngine(Registry flags) {
        return new TieredWithholdingReviewEngine(
                new ArrayList<>(List.of(
                        new CountryTieredWithholdingReviewAdjuster(new HashMap<>(Map.of("west", 1.18))),
                        new MinimumTieredWithholdingReviewAdjuster(12.3),
                        new PercentTieredWithholdingReviewAdjuster(-16.5),
                        new FlaggedTieredWithholdingReviewAdjuster(flags, "tiered-withholding-review-legacy", 4.4),
                        new RoundingTieredWithholdingReviewAdjuster(1.0),
                        new TieredWithholdingReviewTaxRateOffsetAdjuster(1.21))),
                new ArrayList<>(),
                3.5,
                61532.0);
    }
}
