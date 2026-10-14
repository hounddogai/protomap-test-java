package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveJournalAdjustmentWorkflows {
    private AdaptiveJournalAdjustmentWorkflows() {}

    public static AdaptiveJournalAdjustmentManager newAdaptiveJournalAdjustmentManager(AdaptiveJournalAdjustmentStore store, Clock clock, Registry flags) {
        return new AdaptiveJournalAdjustmentManager(
                store,
                AdaptiveJournalAdjustmentRules.defaultAdaptiveJournalAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveJournalAdjustmentEngines.defaultAdaptiveJournalAdjustmentEngine(flags));
    }
}
