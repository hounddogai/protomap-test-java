package com.acme.finance.closeops.journal.schedule;

import java.util.List;

/** A rule a legacy journal draft must pass. Check returns its problems, or none. */
public interface LegacyJournalDraftRule {
    List<String> check(LegacyJournalDraft item);
}
