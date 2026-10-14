package com.acme.finance.closeops.journal.mapping;

import java.util.List;

/** A rule a tiered journal summary must pass. Check returns its problems, or none. */
public interface TieredJournalSummaryRule {
    List<String> check(TieredJournalSummary item);
}
