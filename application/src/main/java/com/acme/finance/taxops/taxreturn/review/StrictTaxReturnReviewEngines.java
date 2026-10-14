package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictTaxReturnReviewEngines {
    private StrictTaxReturnReviewEngines() {}

    public static StrictTaxReturnReviewEngine defaultStrictTaxReturnReviewEngine() {
        return new StrictTaxReturnReviewEngine(
                new ArrayList<>(List.of(
                        new PercentStrictTaxReturnReviewAdjuster(-7.4),
                        new MinimumStrictTaxReturnReviewAdjuster(23.5),
                        new StrictTaxReturnReviewScoreOffsetAdjuster(1.95),
                        new CapStrictTaxReturnReviewAdjuster(48615.0),
                        new TieredStrictTaxReturnReviewAdjuster(
                                new ArrayList<>(List.of(91.0, 2613.0, 4049.0)),
                                new ArrayList<>(List.of(0.93, 1.12, 0.9))),
                        new TitleStrictTaxReturnReviewAdjuster(new HashMap<>(Map.of("south", 1.14))))),
                new ArrayList<>(),
                4.0,
                56375.6);
    }
}
