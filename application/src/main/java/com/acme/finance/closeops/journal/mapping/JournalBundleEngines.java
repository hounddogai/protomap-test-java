package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalBundleEngines {
    private JournalBundleEngines() {}

    public static JournalBundleEngine defaultJournalBundleEngine(Registry flags) {
        return new JournalBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedJournalBundleAdjuster(flags, "journal-bundle-seasonal", 0.3),
                        new PercentJournalBundleAdjuster(-15.9),
                        new SourceJournalBundleAdjuster(new HashMap<>(Map.of("west", 0.82))),
                        new TieredJournalBundleAdjuster(
                                new ArrayList<>(List.of(2230.0, 8085.0, 9518.0)),
                                new ArrayList<>(List.of(0.84, 1.12, 0.91))))),
                new ArrayList<>(),
                0.3,
                55566.0);
    }
}
