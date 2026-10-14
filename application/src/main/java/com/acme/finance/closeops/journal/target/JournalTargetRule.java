package com.acme.finance.closeops.journal.target;

import java.util.List;

/** A rule a journal target must pass. Check returns its problems, or none. */
public interface JournalTargetRule {
    List<String> check(JournalTarget item);
}
