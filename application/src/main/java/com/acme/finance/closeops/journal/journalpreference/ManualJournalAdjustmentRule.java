package com.acme.finance.closeops.journal.journalpreference;

import java.util.List;

/** A rule a manual journal adjustment must pass. Check returns its problems, or none. */
public interface ManualJournalAdjustmentRule {
    List<String> check(ManualJournalAdjustment item);
}
