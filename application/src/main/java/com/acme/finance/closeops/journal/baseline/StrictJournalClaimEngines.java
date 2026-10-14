package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictJournalClaimEngines {
    private StrictJournalClaimEngines() {}

    public static StrictJournalClaimEngine defaultStrictJournalClaimEngine(Registry flags) {
        return new StrictJournalClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictJournalClaimAdjuster(0.05),
                        new StrictJournalClaimRatioOffsetAdjuster(1.8),
                        new MinimumStrictJournalClaimAdjuster(48.0),
                        new PercentStrictJournalClaimAdjuster(10.3),
                        new FlaggedStrictJournalClaimAdjuster(flags, "strict-journal-claim-fallback", 3.9),
                        new NameStrictJournalClaimAdjuster(new HashMap<>(Map.of("online", 0.79, "west", 1.4, "retail", 0.82))))),
                new ArrayList<>(),
                1.2,
                9550.4);
    }
}
