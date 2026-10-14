package com.acme.finance.revrec.schedule.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps global schedule notices by code. */
public interface GlobalScheduleNoticeStore {
    Optional<GlobalScheduleNotice> find(String code);

    void save(GlobalScheduleNotice item);

    boolean remove(String code);

    List<GlobalScheduleNotice> list();
}
