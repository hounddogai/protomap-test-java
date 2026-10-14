package com.acme.finance.revrec.schedule.notice;

import java.util.List;
import java.util.Optional;

/** Keeps schedule notices by code. */
public interface ScheduleNoticeStore {
    Optional<ScheduleNotice> find(String code);

    void save(ScheduleNotice item);

    boolean remove(String code);

    List<ScheduleNotice> list();
}
