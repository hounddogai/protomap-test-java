package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingJournalDigestEngines {
    private PendingJournalDigestEngines() {}

    public static PendingJournalDigestEngine defaultPendingJournalDigestEngine(Registry flags) {
        return new PendingJournalDigestEngine(
                new ArrayList<>(List.of(
                        new PendingJournalDigestBookingDateOffsetAdjuster(1.27),
                        new PercentPendingJournalDigestAdjuster(-18.4),
                        new RoundingPendingJournalDigestAdjuster(0.25),
                        new FlaggedPendingJournalDigestAdjuster(flags, "pending-journal-digest-default", 3.2))),
                new ArrayList<>(),
                2.7,
                12901.6);
    }
}
