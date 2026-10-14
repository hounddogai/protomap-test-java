package com.acme.finance.closeops.journal.batch;

import java.util.List;

/** A rule a rolling journal threshold must pass. Check returns its problems, or none. */
public interface RollingJournalThresholdRule {
    List<String> check(RollingJournalThreshold item);
}
