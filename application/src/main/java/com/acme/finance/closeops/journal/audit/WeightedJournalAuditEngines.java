package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedJournalAuditEngines {
    private WeightedJournalAuditEngines() {}

    public static WeightedJournalAuditEngine defaultWeightedJournalAuditEngine() {
        return new WeightedJournalAuditEngine(
                new ArrayList<>(List.of(
                        new TitleWeightedJournalAuditAdjuster(new HashMap<>(Map.of("east", 0.91))),
                        new WeightedJournalAuditStartsAtOffsetAdjuster(0.12),
                        new CapWeightedJournalAuditAdjuster(22314.0),
                        new RoundingWeightedJournalAuditAdjuster(0.1),
                        new TieredWeightedJournalAuditAdjuster(
                                new ArrayList<>(List.of(4629.0, 8219.0, 9406.0)),
                                new ArrayList<>(List.of(0.83, 1.06, 1.13))),
                        new MinimumWeightedJournalAuditAdjuster(2.8))),
                new ArrayList<>(),
                3.6,
                4174.8);
    }
}
