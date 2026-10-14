package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public final class JournalLedgerRules {
    private JournalLedgerRules() {}

    public static JournalLedgerValidator defaultJournalLedgerValidator() {
        return new JournalLedgerValidator(
                new ArrayList<>(List.of(
                        new JournalLedgerRegionLengthRule(80),
                        new JournalLedgerLabelLengthRule(1000),
                        new JournalLedgerAllowedEntityCodeRule(new ArrayList<>()),
                        new JournalLedgerRequiredEntityCodeRule("journal ledger needs this field"))));
    }
}
