package com.acme.finance.closeops.journal.threshold;

import java.util.List;

/** A rule a pending journal baseline must pass. Check returns its problems, or none. */
public interface PendingJournalBaselineRule {
    List<String> check(PendingJournalBaseline item);
}
