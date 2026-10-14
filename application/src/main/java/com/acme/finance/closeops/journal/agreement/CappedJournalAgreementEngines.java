package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedJournalAgreementEngines {
    private CappedJournalAgreementEngines() {}

    public static CappedJournalAgreementEngine defaultCappedJournalAgreementEngine(Registry flags) {
        return new CappedJournalAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentCappedJournalAgreementAdjuster(-18.0),
                        new CappedJournalAgreementAmountOffsetAdjuster(1.43),
                        new CapCappedJournalAgreementAdjuster(11149.0),
                        new RoundingCappedJournalAgreementAdjuster(0.1),
                        new FlaggedCappedJournalAgreementAdjuster(flags, "capped-journal-agreement-regional", -8.0))),
                new ArrayList<>(),
                0.5,
                97094.1);
    }
}
