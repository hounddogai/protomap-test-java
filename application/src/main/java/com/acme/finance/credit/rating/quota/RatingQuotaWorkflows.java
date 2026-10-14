package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingQuotaWorkflows {
    private RatingQuotaWorkflows() {}

    public static RatingQuotaDesk newRatingQuotaDesk(RatingQuotaStore store, Clock clock) {
        return new RatingQuotaDesk(store, RatingQuotaRules.defaultRatingQuotaValidator(), clock, new ArrayList<>());
    }
}
