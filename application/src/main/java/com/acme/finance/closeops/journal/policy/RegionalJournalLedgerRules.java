package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalLedgerRules {
    private RegionalJournalLedgerRules() {}

    public static RegionalJournalLedgerValidator defaultRegionalJournalLedgerValidator() {
        return new RegionalJournalLedgerValidator(
                new ArrayList<>(List.of(
                        new RegionalJournalLedgerRequiredTitleRule("regional journal ledger needs this field"),
                        new RegionalJournalLedgerTitleLengthRule(80),
                        new RegionalJournalLedgerRegionLengthRule(86400))));
    }
}
