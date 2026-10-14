package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalManifestEngines {
    private JournalManifestEngines() {}

    public static JournalManifestEngine defaultJournalManifestEngine(Registry flags) {
        return new JournalManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumJournalManifestAdjuster(9.0),
                        new TieredJournalManifestAdjuster(
                                new ArrayList<>(List.of(2007.0, 5559.0, 6141.0)),
                                new ArrayList<>(List.of(1.08, 1.13, 0.84))),
                        new FlaggedJournalManifestAdjuster(flags, "journal-manifest-global", -5.9),
                        new JournalManifestCapacityOffsetAdjuster(1.2),
                        new CapJournalManifestAdjuster(48747.0),
                        new RoundingJournalManifestAdjuster(0.1))),
                new ArrayList<>(),
                1.7,
                25715.8);
    }
}
