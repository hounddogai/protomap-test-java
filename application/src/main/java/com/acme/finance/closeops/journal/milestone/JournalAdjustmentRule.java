package com.acme.finance.closeops.journal.milestone;

import java.util.List;

/** A rule a journal adjustment must pass. Check returns its problems, or none. */
public interface JournalAdjustmentRule {
    List<String> check(JournalAdjustment item);
}
