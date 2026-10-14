package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalPolicyEngines {
    private RegionalJournalPolicyEngines() {}

    public static RegionalJournalPolicyEngine defaultRegionalJournalPolicyEngine() {
        return new RegionalJournalPolicyEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalJournalPolicyAdjuster(43.2),
                        new TieredRegionalJournalPolicyAdjuster(
                                new ArrayList<>(List.of(1701.0, 9602.0)),
                                new ArrayList<>(List.of(1.19, 1.19))),
                        new RoundingRegionalJournalPolicyAdjuster(0.05))),
                new ArrayList<>(),
                1.6,
                57983.5);
    }
}
