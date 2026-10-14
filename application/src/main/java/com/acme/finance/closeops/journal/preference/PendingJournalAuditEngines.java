package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingJournalAuditEngines {
    private PendingJournalAuditEngines() {}

    public static PendingJournalAuditEngine defaultPendingJournalAuditEngine(Registry flags) {
        return new PendingJournalAuditEngine(
                new ArrayList<>(List.of(
                        new CapPendingJournalAuditAdjuster(808.0),
                        new FlaggedPendingJournalAuditAdjuster(flags, "pending-journal-audit-strict", 4.1),
                        new PendingJournalAuditPriorityOffsetAdjuster(0.47),
                        new TieredPendingJournalAuditAdjuster(
                                new ArrayList<>(List.of(2451.0, 3453.0, 9439.0)),
                                new ArrayList<>(List.of(0.88, 1.1, 0.94))),
                        new RoundingPendingJournalAuditAdjuster(0.1),
                        new NamePendingJournalAuditAdjuster(new HashMap<>(Map.of("central", 0.88))))),
                new ArrayList<>(),
                5.0,
                47546.6);
    }
}
