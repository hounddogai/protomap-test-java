package com.acme.finance.closeops.journal.metric;

import java.util.List;

/** A rule a journal audit must pass. Check returns its problems, or none. */
public interface JournalAuditRule {
    List<String> check(JournalAudit item);
}
