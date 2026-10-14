package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingManifestWorkflows {
    private RatingManifestWorkflows() {}

    public static RatingManifestService newRatingManifestService(RatingManifestStore store, Clock clock) {
        return new RatingManifestService(
                store,
                RatingManifestRules.defaultRatingManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
