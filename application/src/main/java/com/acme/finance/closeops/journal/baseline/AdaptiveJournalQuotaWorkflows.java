package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveJournalQuotaWorkflows {
    private AdaptiveJournalQuotaWorkflows() {}

    public static AdaptiveJournalQuotaDesk newAdaptiveJournalQuotaDesk(AdaptiveJournalQuotaStore store, Clock clock) {
        return new AdaptiveJournalQuotaDesk(
                store,
                AdaptiveJournalQuotaRules.defaultAdaptiveJournalQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
