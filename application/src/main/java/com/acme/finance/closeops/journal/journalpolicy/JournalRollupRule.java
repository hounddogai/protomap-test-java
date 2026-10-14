package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;

/** A rule a journal rollup must pass. Check returns its problems, or none. */
public interface JournalRollupRule {
    List<String> check(JournalRollup item);
}
