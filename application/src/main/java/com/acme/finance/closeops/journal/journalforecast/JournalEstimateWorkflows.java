package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalEstimateWorkflows {
    private JournalEstimateWorkflows() {}

    public static JournalEstimateService newJournalEstimateService(JournalEstimateStore store, Clock clock) {
        return new JournalEstimateService(
                store,
                JournalEstimateRules.defaultJournalEstimateValidator(),
                clock,
                new ArrayList<>(),
                JournalEstimateEngines.defaultJournalEstimateEngine());
    }
}
