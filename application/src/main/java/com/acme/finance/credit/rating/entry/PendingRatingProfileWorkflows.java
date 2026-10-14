package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingRatingProfileWorkflows {
    private PendingRatingProfileWorkflows() {}

    public static PendingRatingProfileDesk newPendingRatingProfileDesk(PendingRatingProfileStore store, Clock clock) {
        return new PendingRatingProfileDesk(
                store,
                PendingRatingProfileRules.defaultPendingRatingProfileValidator(),
                clock,
                new ArrayList<>(),
                PendingRatingProfileEngines.defaultPendingRatingProfileEngine());
    }
}
