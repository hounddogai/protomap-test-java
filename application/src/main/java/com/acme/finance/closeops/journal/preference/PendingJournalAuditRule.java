package com.acme.finance.closeops.journal.preference;

import java.util.List;

/** A rule a pending journal audit must pass. Check returns its problems, or none. */
public interface PendingJournalAuditRule {
    List<String> check(PendingJournalAudit item);
}
