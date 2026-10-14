package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.List;
import java.util.Optional;

/** Keeps strict schedule notices by code. */
public interface StrictScheduleNoticeStore {
    Optional<StrictScheduleNotice> find(String code);

    void save(StrictScheduleNotice item);

    boolean remove(String code);

    List<StrictScheduleNotice> list();
}
