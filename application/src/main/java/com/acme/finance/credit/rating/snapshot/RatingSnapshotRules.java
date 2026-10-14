package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class RatingSnapshotRules {
    private RatingSnapshotRules() {}

    public static RatingSnapshotValidator defaultRatingSnapshotValidator() {
        return new RatingSnapshotValidator(
                new ArrayList<>(List.of(
                        new RatingSnapshotRequiredCurrencyRule("rating snapshot needs this field"),
                        new RatingSnapshotRequiredCodeRule("rating snapshot needs a value"),
                        new RatingSnapshotThresholdRangeRule(0.8, 1869.0),
                        new RatingSnapshotValueDateRangeRule(64, 80),
                        new RatingSnapshotTimezoneLengthRule(3600))));
    }
}
