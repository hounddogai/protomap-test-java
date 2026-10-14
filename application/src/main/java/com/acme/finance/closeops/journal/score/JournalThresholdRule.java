package com.acme.finance.closeops.journal.score;

import java.util.List;

/** A rule a journal threshold must pass. Check returns its problems, or none. */
public interface JournalThresholdRule {
    List<String> check(JournalThreshold item);
}
