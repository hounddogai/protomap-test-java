package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackJournalPolicyWorkflows {
    private FallbackJournalPolicyWorkflows() {}

    public static FallbackJournalPolicyDesk newFallbackJournalPolicyDesk(FallbackJournalPolicyStore store, Clock clock) {
        return new FallbackJournalPolicyDesk(
                store,
                FallbackJournalPolicyRules.defaultFallbackJournalPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
