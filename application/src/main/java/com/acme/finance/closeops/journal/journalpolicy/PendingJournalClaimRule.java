package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;

/** A rule a pending journal claim must pass. Check returns its problems, or none. */
public interface PendingJournalClaimRule {
    List<String> check(PendingJournalClaim item);
}
