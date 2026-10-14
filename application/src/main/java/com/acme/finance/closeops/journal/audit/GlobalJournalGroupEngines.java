package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalJournalGroupEngines {
    private GlobalJournalGroupEngines() {}

    public static GlobalJournalGroupEngine defaultGlobalJournalGroupEngine() {
        return new GlobalJournalGroupEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalJournalGroupAdjuster(
                                new ArrayList<>(List.of(6593.0, 8374.0, 9926.0)),
                                new ArrayList<>(List.of(0.93, 0.93, 1.1))),
                        new PercentGlobalJournalGroupAdjuster(-3.1),
                        new GlobalJournalGroupLimitOffsetAdjuster(1.47),
                        new CapGlobalJournalGroupAdjuster(2101.0))),
                new ArrayList<>(),
                3.5,
                15274.9);
    }
}
