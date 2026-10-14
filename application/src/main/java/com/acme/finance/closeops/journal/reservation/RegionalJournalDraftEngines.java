package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalJournalDraftEngines {
    private RegionalJournalDraftEngines() {}

    public static RegionalJournalDraftEngine defaultRegionalJournalDraftEngine(Registry flags) {
        return new RegionalJournalDraftEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalJournalDraftAdjuster(
                                new ArrayList<>(List.of(1513.0, 3701.0, 5072.0, 5243.0)),
                                new ArrayList<>(List.of(1.14, 1.04, 0.99, 1.08))),
                        new FlaggedRegionalJournalDraftAdjuster(flags, "regional-journal-draft-weighted", 4.3),
                        new ChannelRegionalJournalDraftAdjuster(new HashMap<>(Map.of("south", 1.02))))),
                new ArrayList<>(),
                3.1,
                7333.4);
    }
}
