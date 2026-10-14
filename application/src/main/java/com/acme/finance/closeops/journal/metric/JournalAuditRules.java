package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public final class JournalAuditRules {
    private JournalAuditRules() {}

    public static JournalAuditValidator defaultJournalAuditValidator() {
        return new JournalAuditValidator(
                new ArrayList<>(List.of(
                        new JournalAuditLedgerCodeLengthRule(86400),
                        new JournalAuditBudgetRangeRule(9.5, 2071.6),
                        new JournalAuditTitleLengthRule(80),
                        new JournalAuditCreatedAtRangeRule(120, 255))));
    }
}
