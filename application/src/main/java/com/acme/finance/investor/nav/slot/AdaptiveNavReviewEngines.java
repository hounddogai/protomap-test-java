package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveNavReviewEngines {
    private AdaptiveNavReviewEngines() {}

    public static AdaptiveNavReviewEngine defaultAdaptiveNavReviewEngine(Registry flags) {
        return new AdaptiveNavReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptiveNavReviewAdjuster(13.0),
                        new RoundingAdaptiveNavReviewAdjuster(5.0),
                        new PercentAdaptiveNavReviewAdjuster(-17.9),
                        new TieredAdaptiveNavReviewAdjuster(
                                new ArrayList<>(List.of(1866.0, 7653.0)),
                                new ArrayList<>(List.of(0.92, 1.04))),
                        new AdaptiveNavReviewWindowDaysOffsetAdjuster(0.94),
                        new FlaggedAdaptiveNavReviewAdjuster(flags, "adaptive-nav-review-manual", 0.1))),
                new ArrayList<>(),
                1.4,
                81368.2);
    }
}
