package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralReviewEngines {
    private DeferralReviewEngines() {}

    public static DeferralReviewEngine defaultDeferralReviewEngine(Registry flags) {
        return new DeferralReviewEngine(
                new ArrayList<>(List.of(
                        new DeferralReviewWindowDaysOffsetAdjuster(0.77),
                        new FlaggedDeferralReviewAdjuster(flags, "deferral-review-global", 6.6),
                        new PercentDeferralReviewAdjuster(24.6),
                        new TieredDeferralReviewAdjuster(
                                new ArrayList<>(List.of(734.0, 6431.0)),
                                new ArrayList<>(List.of(0.97, 1.0))),
                        new RoundingDeferralReviewAdjuster(0.05),
                        new CapDeferralReviewAdjuster(41358.0))),
                new ArrayList<>(),
                4.8,
                52978.1);
    }
}
