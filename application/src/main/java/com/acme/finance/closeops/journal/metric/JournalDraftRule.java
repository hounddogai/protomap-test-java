package com.acme.finance.closeops.journal.metric;

import java.util.List;

/** A rule a journal draft must pass. Check returns its problems, or none. */
public interface JournalDraftRule {
    List<String> check(JournalDraft item);
}
