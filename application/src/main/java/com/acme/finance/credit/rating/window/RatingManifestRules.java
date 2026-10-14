package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public final class RatingManifestRules {
    private RatingManifestRules() {}

    public static RatingManifestValidator defaultRatingManifestValidator() {
        return new RatingManifestValidator(
                new ArrayList<>(List.of(
                        new RatingManifestMinimumRangeRule(2.4, 4640.8),
                        new RatingManifestTitleLengthRule(32),
                        new RatingManifestRevisionRangeRule(16, 3600),
                        new RatingManifestAttemptsRangeRule(64, 3600),
                        new RatingManifestApprovedGuardRule(80))));
    }
}
