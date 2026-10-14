package com.acme.finance.closeops.journal.score;

import java.util.List;
import java.util.Optional;

/** Keeps journal schedules by code. */
public interface JournalScheduleStore {
    Optional<JournalSchedule> find(String code);

    void save(JournalSchedule item);

    boolean remove(String code);

    List<JournalSchedule> list();
}
