package com.acme.finance.closeops.journal.journalforecast;

import java.util.List;

/** A rule a journal estimate must pass. Check returns its problems, or none. */
public interface JournalEstimateRule {
    List<String> check(JournalEstimate item);
}
