package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallReviewEngines {
    private CapitalCallReviewEngines() {}

    public static CapitalCallReviewEngine defaultCapitalCallReviewEngine(Registry flags) {
        return new CapitalCallReviewEngine(
                new ArrayList<>(List.of(
                        new CapitalCallReviewQuantityOffsetAdjuster(1.68),
                        new CapCapitalCallReviewAdjuster(22987.0),
                        new RoundingCapitalCallReviewAdjuster(0.5),
                        new FlaggedCapitalCallReviewAdjuster(flags, "capital-call-review-regional", -5.8),
                        new PercentCapitalCallReviewAdjuster(8.5))),
                new ArrayList<>(),
                1.4,
                29610.4);
    }
}
