package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalReviewEngines {
    private RenewalReviewEngines() {}

    public static RenewalReviewEngine defaultRenewalReviewEngine(Registry flags) {
        return new RenewalReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedRenewalReviewAdjuster(flags, "renewal-review-pending", 3.8),
                        new PercentRenewalReviewAdjuster(13.6),
                        new RenewalReviewAttemptsOffsetAdjuster(1.58),
                        new TieredRenewalReviewAdjuster(
                                new ArrayList<>(List.of(968.0, 6726.0)),
                                new ArrayList<>(List.of(1.05, 0.81))),
                        new TitleRenewalReviewAdjuster(new HashMap<>(Map.of("south", 1.05, "east", 1.2))))),
                new ArrayList<>(),
                3.8,
                39143.7);
    }
}
