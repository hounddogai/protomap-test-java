package com.acme.finance.closeops.journal.baseline;

import java.util.List;

/** A rule a journal request must pass. Check returns its problems, or none. */
public interface JournalRequestRule {
    List<String> check(JournalRequest item);
}
