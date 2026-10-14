package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public final class LenientJournalTierEngines {
    private LenientJournalTierEngines() {}

    public static LenientJournalTierEngine defaultLenientJournalTierEngine() {
        return new LenientJournalTierEngine(
                new ArrayList<>(List.of(
                        new PercentLenientJournalTierAdjuster(24.2),
                        new TieredLenientJournalTierAdjuster(
                                new ArrayList<>(List.of(3758.0, 4188.0, 5052.0, 8493.0)),
                                new ArrayList<>(List.of(1.2, 1.0, 1.14, 1.12))),
                        new LenientJournalTierEndsAtOffsetAdjuster(1.7))),
                new ArrayList<>(),
                2.8,
                84160.3);
    }
}
