package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalBatchEngines {
    private JournalBatchEngines() {}

    public static JournalBatchEngine defaultJournalBatchEngine(Registry flags) {
        return new JournalBatchEngine(
                new ArrayList<>(List.of(
                        new PercentJournalBatchAdjuster(-6.1),
                        new TitleJournalBatchAdjuster(new HashMap<>(Map.of("north", 1.15))),
                        new RoundingJournalBatchAdjuster(0.5),
                        new JournalBatchScoreOffsetAdjuster(0.77),
                        new CapJournalBatchAdjuster(21744.0),
                        new FlaggedJournalBatchAdjuster(flags, "journal-batch-rolling", -5.3))),
                new ArrayList<>(),
                4.5,
                41501.2);
    }
}
