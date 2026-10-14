package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalJournalAllocationWorkflows {
    private GlobalJournalAllocationWorkflows() {}

    public static GlobalJournalAllocationManager newGlobalJournalAllocationManager(GlobalJournalAllocationStore store, Clock clock) {
        return new GlobalJournalAllocationManager(
                store,
                GlobalJournalAllocationRules.defaultGlobalJournalAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
