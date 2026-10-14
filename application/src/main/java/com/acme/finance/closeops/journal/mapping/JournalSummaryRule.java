package com.acme.finance.closeops.journal.mapping;

import java.util.List;

/** A rule a journal summary must pass. Check returns its problems, or none. */
public interface JournalSummaryRule {
    List<String> check(JournalSummary item);
}
