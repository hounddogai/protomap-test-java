package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolReviewWorkflows {
    private PoolReviewWorkflows() {}

    public static PoolReviewManager newPoolReviewManager(PoolReviewStore store, Clock clock) {
        return new PoolReviewManager(store, PoolReviewRules.defaultPoolReviewValidator(), clock, new ArrayList<>());
    }
}
