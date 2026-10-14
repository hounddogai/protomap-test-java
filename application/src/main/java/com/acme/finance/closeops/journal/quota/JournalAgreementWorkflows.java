package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalAgreementWorkflows {
    private JournalAgreementWorkflows() {}

    public static JournalAgreementWorkflow newJournalAgreementWorkflow(JournalAgreementStore store, Clock clock) {
        return new JournalAgreementWorkflow(
                store,
                JournalAgreementRules.defaultJournalAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
