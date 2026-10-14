package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictJournalPreferenceEngines {
    private StrictJournalPreferenceEngines() {}

    public static StrictJournalPreferenceEngine defaultStrictJournalPreferenceEngine(Registry flags) {
        return new StrictJournalPreferenceEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictJournalPreferenceAdjuster(flags, "strict-journal-preference-batched", -9.6),
                        new RoundingStrictJournalPreferenceAdjuster(5.0),
                        new StrictJournalPreferenceWindowDaysOffsetAdjuster(1.74),
                        new MinimumStrictJournalPreferenceAdjuster(44.2))),
                new ArrayList<>(),
                3.3,
                16897.6);
    }
}
