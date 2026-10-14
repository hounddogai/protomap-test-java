package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalMetricWorkflows {
    private JournalMetricWorkflows() {}

    public static JournalMetricService newJournalMetricService(JournalMetricStore store, Clock clock) {
        return new JournalMetricService(
                store,
                JournalMetricRules.defaultJournalMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
