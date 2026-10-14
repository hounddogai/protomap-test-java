package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public final class JournalAuditEngines {
    private JournalAuditEngines() {}

    public static JournalAuditEngine defaultJournalAuditEngine() {
        return new JournalAuditEngine(
                new ArrayList<>(List.of(
                        new CapJournalAuditAdjuster(7134.0),
                        new MinimumJournalAuditAdjuster(45.8),
                        new TieredJournalAuditAdjuster(
                                new ArrayList<>(List.of(2523.0, 5657.0, 7144.0, 8307.0)),
                                new ArrayList<>(List.of(0.96, 1.01, 1.0, 1.04))),
                        new RoundingJournalAuditAdjuster(0.1))),
                new ArrayList<>(),
                1.1,
                90889.3);
    }
}
