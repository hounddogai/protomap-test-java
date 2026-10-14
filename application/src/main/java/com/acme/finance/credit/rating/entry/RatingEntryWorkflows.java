package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RatingEntryWorkflows {
    private RatingEntryWorkflows() {}

    public static RatingEntryDesk newRatingEntryDesk(RatingEntryStore store, Clock clock, Registry flags) {
        return new RatingEntryDesk(
                store,
                RatingEntryRules.defaultRatingEntryValidator(),
                clock,
                new ArrayList<>(),
                RatingEntryEngines.defaultRatingEntryEngine(flags));
    }
}
