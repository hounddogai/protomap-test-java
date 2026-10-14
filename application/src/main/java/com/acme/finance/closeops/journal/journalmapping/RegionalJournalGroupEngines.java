package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalGroupEngines {
    private RegionalJournalGroupEngines() {}

    public static RegionalJournalGroupEngine defaultRegionalJournalGroupEngine() {
        return new RegionalJournalGroupEngine(
                new ArrayList<>(List.of(
                        new RegionalJournalGroupBookingDateOffsetAdjuster(0.6),
                        new MinimumRegionalJournalGroupAdjuster(24.3),
                        new PercentRegionalJournalGroupAdjuster(6.2),
                        new TieredRegionalJournalGroupAdjuster(
                                new ArrayList<>(List.of(5930.0, 7009.0)),
                                new ArrayList<>(List.of(0.8, 0.99))),
                        new CapRegionalJournalGroupAdjuster(48725.0))),
                new ArrayList<>(),
                4.0,
                75703.0);
    }
}
