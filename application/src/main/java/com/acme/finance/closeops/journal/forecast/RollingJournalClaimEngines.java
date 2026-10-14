package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingJournalClaimEngines {
    private RollingJournalClaimEngines() {}

    public static RollingJournalClaimEngine defaultRollingJournalClaimEngine(Registry flags) {
        return new RollingJournalClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingJournalClaimAdjuster(39.0),
                        new PercentRollingJournalClaimAdjuster(-15.6),
                        new FlaggedRollingJournalClaimAdjuster(flags, "rolling-journal-claim-rolling", 3.0))),
                new ArrayList<>(),
                0.9,
                51144.7);
    }
}
