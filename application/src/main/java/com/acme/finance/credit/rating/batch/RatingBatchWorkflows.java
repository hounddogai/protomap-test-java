package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingBatchWorkflows {
    private RatingBatchWorkflows() {}

    public static RatingBatchDesk newRatingBatchDesk(RatingBatchStore store, Clock clock) {
        return new RatingBatchDesk(store, RatingBatchRules.defaultRatingBatchValidator(), clock, new ArrayList<>());
    }
}
