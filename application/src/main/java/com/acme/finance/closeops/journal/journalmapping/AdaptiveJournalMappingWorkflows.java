package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveJournalMappingWorkflows {
    private AdaptiveJournalMappingWorkflows() {}

    public static AdaptiveJournalMappingCoordinator newAdaptiveJournalMappingCoordinator(AdaptiveJournalMappingStore store, Clock clock) {
        return new AdaptiveJournalMappingCoordinator(
                store,
                AdaptiveJournalMappingRules.defaultAdaptiveJournalMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
