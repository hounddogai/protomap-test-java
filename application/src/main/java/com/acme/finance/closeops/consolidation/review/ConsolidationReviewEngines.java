package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationReviewEngines {
    private ConsolidationReviewEngines() {}

    public static ConsolidationReviewEngine defaultConsolidationReviewEngine(Registry flags) {
        return new ConsolidationReviewEngine(
                new ArrayList<>(List.of(
                        new CapConsolidationReviewAdjuster(1663.0),
                        new RoundingConsolidationReviewAdjuster(0.25),
                        new MinimumConsolidationReviewAdjuster(45.2),
                        new FlaggedConsolidationReviewAdjuster(flags, "consolidation-review-lenient", 2.0))),
                new ArrayList<>(),
                1.3,
                65747.8);
    }
}
