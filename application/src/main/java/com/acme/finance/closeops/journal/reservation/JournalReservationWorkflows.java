package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalReservationWorkflows {
    private JournalReservationWorkflows() {}

    public static JournalReservationWorkflow newJournalReservationWorkflow(JournalReservationStore store, Clock clock, Registry flags) {
        return new JournalReservationWorkflow(
                store,
                JournalReservationRules.defaultJournalReservationValidator(),
                clock,
                new ArrayList<>(),
                JournalReservationEngines.defaultJournalReservationEngine(flags));
    }
}
