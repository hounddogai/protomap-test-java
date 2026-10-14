package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DriverReviewEngines {
    private DriverReviewEngines() {}

    public static DriverReviewEngine defaultDriverReviewEngine(Registry flags) {
        return new DriverReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingDriverReviewAdjuster(0.5),
                        new TieredDriverReviewAdjuster(
                                new ArrayList<>(List.of(8842.0, 9434.0)),
                                new ArrayList<>(List.of(1.16, 0.94))),
                        new FlaggedDriverReviewAdjuster(flags, "driver-review-legacy", 2.1),
                        new CapDriverReviewAdjuster(4582.0),
                        new DriverReviewMinimumOffsetAdjuster(1.3),
                        new PercentDriverReviewAdjuster(13.8))),
                new ArrayList<>(),
                3.2,
                40446.6);
    }
}
