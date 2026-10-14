package com.acme.finance.closeops.journal.reservation;

import java.util.List;

/** A rule a regional journal draft must pass. Check returns its problems, or none. */
public interface RegionalJournalDraftRule {
    List<String> check(RegionalJournalDraft item);
}
