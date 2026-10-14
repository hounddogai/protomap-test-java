package com.acme.finance.closeops.journal.preference;

import java.util.List;

/** A rule a journal assignment must pass. Check returns its problems, or none. */
public interface JournalAssignmentRule {
    List<String> check(JournalAssignment item);
}
