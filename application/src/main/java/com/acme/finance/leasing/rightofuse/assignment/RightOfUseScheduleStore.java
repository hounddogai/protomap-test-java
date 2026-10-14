package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps right of use schedules by code. */
public interface RightOfUseScheduleStore {
    Optional<RightOfUseSchedule> find(String code);

    void save(RightOfUseSchedule item);

    boolean remove(String code);

    List<RightOfUseSchedule> list();
}
