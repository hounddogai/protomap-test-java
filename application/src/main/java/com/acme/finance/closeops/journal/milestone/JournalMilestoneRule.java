package com.acme.finance.closeops.journal.milestone;

import java.util.List;

/** A rule a journal milestone must pass. Check returns its problems, or none. */
public interface JournalMilestoneRule {
    List<String> check(JournalMilestone item);
}
