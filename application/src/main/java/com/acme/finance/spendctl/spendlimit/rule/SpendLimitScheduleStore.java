package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit schedules by code. */
public interface SpendLimitScheduleStore {
    Optional<SpendLimitSchedule> find(String code);

    void save(SpendLimitSchedule item);

    boolean remove(String code);

    List<SpendLimitSchedule> list();
}
