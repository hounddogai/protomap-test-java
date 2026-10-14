package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class LegacyJournalDraftEngines {
    private LegacyJournalDraftEngines() {}

    public static LegacyJournalDraftEngine defaultLegacyJournalDraftEngine() {
        return new LegacyJournalDraftEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyJournalDraftAdjuster(-24.1),
                        new RoundingLegacyJournalDraftAdjuster(0.5),
                        new TieredLegacyJournalDraftAdjuster(
                                new ArrayList<>(List.of(2403.0, 3805.0, 5329.0, 5462.0)),
                                new ArrayList<>(List.of(1.05, 0.91, 0.92, 0.94))))),
                new ArrayList<>(),
                3.1,
                80423.9);
    }
}
