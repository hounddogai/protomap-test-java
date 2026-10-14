package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredPerformanceObligationReviewWorkflows {
    private TieredPerformanceObligationReviewWorkflows() {}

    public static TieredPerformanceObligationReviewService newTieredPerformanceObligationReviewService(TieredPerformanceObligationReviewStore store, Clock clock) {
        return new TieredPerformanceObligationReviewService(
                store,
                TieredPerformanceObligationReviewRules.defaultTieredPerformanceObligationReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
