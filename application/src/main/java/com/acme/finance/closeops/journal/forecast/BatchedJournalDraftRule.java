package com.acme.finance.closeops.journal.forecast;

import java.util.List;

/** A rule a batched journal draft must pass. Check returns its problems, or none. */
public interface BatchedJournalDraftRule {
    List<String> check(BatchedJournalDraft item);
}
