package com.acme.finance.closeops.journal.forecast;

import java.util.List;

/** A rule a default journal bundle must pass. Check returns its problems, or none. */
public interface DefaultJournalBundleRule {
    List<String> check(DefaultJournalBundle item);
}
