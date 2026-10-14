package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalGroupEngines {
    private JournalGroupEngines() {}

    public static JournalGroupEngine defaultJournalGroupEngine(Registry flags) {
        return new JournalGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedJournalGroupAdjuster(flags, "journal-group-pending", -1.7),
                        new ChannelJournalGroupAdjuster(new HashMap<>(Map.of("east", 1.1))),
                        new TieredJournalGroupAdjuster(
                                new ArrayList<>(List.of(690.0, 3514.0)),
                                new ArrayList<>(List.of(1.05, 1.15))),
                        new RoundingJournalGroupAdjuster(0.25),
                        new CapJournalGroupAdjuster(13152.0))),
                new ArrayList<>(),
                1.7,
                52145.4);
    }
}
