package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedJournalAgreementWorkflows {
    private CappedJournalAgreementWorkflows() {}

    public static CappedJournalAgreementWorkflow newCappedJournalAgreementWorkflow(CappedJournalAgreementStore store, Clock clock, Registry flags) {
        return new CappedJournalAgreementWorkflow(
                store,
                CappedJournalAgreementRules.defaultCappedJournalAgreementValidator(),
                clock,
                new ArrayList<>(),
                CappedJournalAgreementEngines.defaultCappedJournalAgreementEngine(flags));
    }
}
