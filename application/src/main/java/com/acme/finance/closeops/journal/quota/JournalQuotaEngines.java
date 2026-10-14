package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalQuotaEngines {
    private JournalQuotaEngines() {}

    public static JournalQuotaEngine defaultJournalQuotaEngine() {
        return new JournalQuotaEngine(
                new ArrayList<>(List.of(
                        new TieredJournalQuotaAdjuster(
                                new ArrayList<>(List.of(5132.0, 9713.0)),
                                new ArrayList<>(List.of(0.96, 0.95))),
                        new RoundingJournalQuotaAdjuster(0.1),
                        new MinimumJournalQuotaAdjuster(13.5),
                        new CategoryJournalQuotaAdjuster(new HashMap<>(Map.of("east", 0.81))),
                        new CapJournalQuotaAdjuster(30264.0))),
                new ArrayList<>(),
                4.4,
                84367.0);
    }
}
