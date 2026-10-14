package com.acme.finance.closeops.journal.mapping;

import java.util.List;

/** A rule a journal bundle must pass. Check returns its problems, or none. */
public interface JournalBundleRule {
    List<String> check(JournalBundle item);
}
