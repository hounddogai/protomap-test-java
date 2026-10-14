package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public final class PendingJournalAuditRules {
    private PendingJournalAuditRules() {}

    public static PendingJournalAuditValidator defaultPendingJournalAuditValidator() {
        return new PendingJournalAuditValidator(
                new ArrayList<>(List.of(
                        new PendingJournalAuditPriorityRangeRule(80, 120),
                        new PendingJournalAuditRequiredDescriptionRule("pending journal audit needs a value"),
                        new PendingJournalAuditDescriptionLengthRule(86400))));
    }
}
