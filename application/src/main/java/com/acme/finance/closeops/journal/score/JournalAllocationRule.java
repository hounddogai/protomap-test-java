package com.acme.finance.closeops.journal.score;

import java.util.List;

/** A rule a journal allocation must pass. Check returns its problems, or none. */
public interface JournalAllocationRule {
    List<String> check(JournalAllocation item);
}
