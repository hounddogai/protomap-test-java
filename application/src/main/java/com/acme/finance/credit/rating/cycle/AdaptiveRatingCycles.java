package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;

public final class AdaptiveRatingCycles {
    private AdaptiveRatingCycles() {}

    /** Starts a adaptive rating cycle in status draft. */
    public static AdaptiveRatingCycle newAdaptiveRatingCycle(String code, String title) {
        return new AdaptiveRatingCycle(code, title, 0.0, 0.0, new ArrayList<>(), AdaptiveRatingCycleStatus.DRAFT);
    }
}
