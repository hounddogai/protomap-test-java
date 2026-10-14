package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive right of use schedules by code. */
public interface AdaptiveRightOfUseScheduleStore {
    Optional<AdaptiveRightOfUseSchedule> find(String code);

    void save(AdaptiveRightOfUseSchedule item);

    boolean remove(String code);

    List<AdaptiveRightOfUseSchedule> list();
}
