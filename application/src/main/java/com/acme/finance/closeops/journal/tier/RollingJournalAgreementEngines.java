package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingJournalAgreementEngines {
    private RollingJournalAgreementEngines() {}

    public static RollingJournalAgreementEngine defaultRollingJournalAgreementEngine(Registry flags) {
        return new RollingJournalAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingJournalAgreementAdjuster(flags, "rolling-journal-agreement-tiered", 3.6),
                        new CapRollingJournalAgreementAdjuster(39061.0),
                        new TieredRollingJournalAgreementAdjuster(
                                new ArrayList<>(List.of(3729.0, 7546.0)),
                                new ArrayList<>(List.of(1.13, 1.01))))),
                new ArrayList<>(),
                1.0,
                37500.3);
    }
}
