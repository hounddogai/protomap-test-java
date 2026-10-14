package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingJournalAgreementWorkflows {
    private RollingJournalAgreementWorkflows() {}

    public static RollingJournalAgreementDesk newRollingJournalAgreementDesk(RollingJournalAgreementStore store, Clock clock, Registry flags) {
        return new RollingJournalAgreementDesk(
                store,
                RollingJournalAgreementRules.defaultRollingJournalAgreementValidator(),
                clock,
                new ArrayList<>(),
                RollingJournalAgreementEngines.defaultRollingJournalAgreementEngine(flags));
    }
}
