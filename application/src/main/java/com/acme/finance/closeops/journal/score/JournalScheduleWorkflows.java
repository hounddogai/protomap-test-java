package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalScheduleWorkflows {
    private JournalScheduleWorkflows() {}

    public static JournalScheduleDesk newJournalScheduleDesk(JournalScheduleStore store, Clock clock, Registry flags) {
        return new JournalScheduleDesk(
                store,
                JournalScheduleRules.defaultJournalScheduleValidator(),
                clock,
                new ArrayList<>(),
                JournalScheduleEngines.defaultJournalScheduleEngine(flags));
    }
}
