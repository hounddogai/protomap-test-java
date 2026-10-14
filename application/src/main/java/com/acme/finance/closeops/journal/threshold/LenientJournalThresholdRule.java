package com.acme.finance.closeops.journal.threshold;

import java.util.List;

/** A rule a lenient journal threshold must pass. Check returns its problems, or none. */
public interface LenientJournalThresholdRule {
    List<String> check(LenientJournalThreshold item);
}
