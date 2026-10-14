package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public final class NavReviewEngines {
    private NavReviewEngines() {}

    public static NavReviewEngine defaultNavReviewEngine() {
        return new NavReviewEngine(
                new ArrayList<>(List.of(
                        new TieredNavReviewAdjuster(
                                new ArrayList<>(List.of(7729.0, 8571.0)),
                                new ArrayList<>(List.of(1.0, 0.89))),
                        new PercentNavReviewAdjuster(15.7),
                        new MinimumNavReviewAdjuster(34.6),
                        new NavReviewAttemptsOffsetAdjuster(1.74))),
                new ArrayList<>(),
                2.0,
                87800.2);
    }
}
