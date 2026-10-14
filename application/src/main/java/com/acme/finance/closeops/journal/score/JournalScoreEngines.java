package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalScoreEngines {
    private JournalScoreEngines() {}

    public static JournalScoreEngine defaultJournalScoreEngine(Registry flags) {
        return new JournalScoreEngine(
                new ArrayList<>(List.of(
                        new TitleJournalScoreAdjuster(new HashMap<>(Map.of("retail", 1.2, "online", 1.12))),
                        new FlaggedJournalScoreAdjuster(flags, "journal-score-manual", 7.7),
                        new MinimumJournalScoreAdjuster(10.5))),
                new ArrayList<>(),
                3.4,
                79778.3);
    }
}
