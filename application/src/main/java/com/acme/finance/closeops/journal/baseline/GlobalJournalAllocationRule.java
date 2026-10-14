package com.acme.finance.closeops.journal.baseline;

import java.util.List;

/** A rule a global journal allocation must pass. Check returns its problems, or none. */
public interface GlobalJournalAllocationRule {
    List<String> check(GlobalJournalAllocation item);
}
