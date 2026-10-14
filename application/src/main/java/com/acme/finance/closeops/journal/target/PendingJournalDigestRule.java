package com.acme.finance.closeops.journal.target;

import java.util.List;

/** A rule a pending journal digest must pass. Check returns its problems, or none. */
public interface PendingJournalDigestRule {
    List<String> check(PendingJournalDigest item);
}
