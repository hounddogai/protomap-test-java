package com.acme.finance.closeops.journal.target;

import java.util.List;

/** A rule a seasonal journal bundle must pass. Check returns its problems, or none. */
public interface SeasonalJournalBundleRule {
    List<String> check(SeasonalJournalBundle item);
}
