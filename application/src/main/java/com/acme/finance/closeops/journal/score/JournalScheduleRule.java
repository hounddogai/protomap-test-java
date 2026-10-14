package com.acme.finance.closeops.journal.score;

import java.util.List;

/** A rule a journal schedule must pass. Check returns its problems, or none. */
public interface JournalScheduleRule {
    List<String> check(JournalSchedule item);
}
