package com.acme.finance.closeops.journal.target;

import java.util.List;

/** A rule a seasonal journal draft must pass. Check returns its problems, or none. */
public interface SeasonalJournalDraftRule {
    List<String> check(SeasonalJournalDraft item);
}
