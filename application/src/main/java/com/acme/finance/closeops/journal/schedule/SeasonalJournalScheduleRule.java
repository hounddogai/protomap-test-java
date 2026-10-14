package com.acme.finance.closeops.journal.schedule;

import java.util.List;

/** A rule a seasonal journal schedule must pass. Check returns its problems, or none. */
public interface SeasonalJournalScheduleRule {
    List<String> check(SeasonalJournalSchedule item);
}
