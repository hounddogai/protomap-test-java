package com.acme.finance.closeops.journal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal journal schedules by code. */
public interface SeasonalJournalScheduleStore {
    Optional<SeasonalJournalSchedule> find(String code);

    void save(SeasonalJournalSchedule item);

    boolean remove(String code);

    List<SeasonalJournalSchedule> list();
}
