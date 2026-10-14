package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingJournalClaimWorkflows {
    private RollingJournalClaimWorkflows() {}

    public static RollingJournalClaimCoordinator newRollingJournalClaimCoordinator(RollingJournalClaimStore store, Clock clock, Registry flags) {
        return new RollingJournalClaimCoordinator(
                store,
                RollingJournalClaimRules.defaultRollingJournalClaimValidator(),
                clock,
                new ArrayList<>(),
                RollingJournalClaimEngines.defaultRollingJournalClaimEngine(flags));
    }
}
