package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualRatingEntryWorkflows {
    private ManualRatingEntryWorkflows() {}

    public static ManualRatingEntryManager newManualRatingEntryManager(ManualRatingEntryStore store, Clock clock, Registry flags) {
        return new ManualRatingEntryManager(
                store,
                ManualRatingEntryRules.defaultManualRatingEntryValidator(),
                clock,
                new ArrayList<>(),
                ManualRatingEntryEngines.defaultManualRatingEntryEngine(flags));
    }
}
