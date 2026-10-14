package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedJournalDraftEngines {
    private BatchedJournalDraftEngines() {}

    public static BatchedJournalDraftEngine defaultBatchedJournalDraftEngine(Registry flags) {
        return new BatchedJournalDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedJournalDraftAdjuster(5.0),
                        new TieredBatchedJournalDraftAdjuster(
                                new ArrayList<>(List.of(818.0, 6700.0, 8071.0)),
                                new ArrayList<>(List.of(0.96, 0.97, 0.85))),
                        new FlaggedBatchedJournalDraftAdjuster(flags, "batched-journal-draft-adaptive", -1.1),
                        new CapBatchedJournalDraftAdjuster(7405.0),
                        new LocaleBatchedJournalDraftAdjuster(new HashMap<>(Map.of("online", 0.96))))),
                new ArrayList<>(),
                1.0,
                55400.5);
    }
}
