package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultJournalBundleEngines {
    private DefaultJournalBundleEngines() {}

    public static DefaultJournalBundleEngine defaultDefaultJournalBundleEngine(Registry flags) {
        return new DefaultJournalBundleEngine(
                new ArrayList<>(List.of(
                        new CapDefaultJournalBundleAdjuster(15902.0),
                        new FlaggedDefaultJournalBundleAdjuster(flags, "default-journal-bundle-regional", -0.4),
                        new TitleDefaultJournalBundleAdjuster(new HashMap<>(Map.of("north", 1.25, "central", 1.05))),
                        new MinimumDefaultJournalBundleAdjuster(9.8),
                        new RoundingDefaultJournalBundleAdjuster(5.0),
                        new TieredDefaultJournalBundleAdjuster(
                                new ArrayList<>(List.of(3711.0, 4744.0, 6349.0, 6571.0)),
                                new ArrayList<>(List.of(1.2, 1.19, 1.05, 1.09))))),
                new ArrayList<>(),
                0.6,
                7270.0);
    }
}
