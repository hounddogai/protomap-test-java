package com.acme.finance.regreport.filing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive filing schedules by code. */
public interface AdaptiveFilingScheduleStore {
    Optional<AdaptiveFilingSchedule> find(String code);

    void save(AdaptiveFilingSchedule item);

    boolean remove(String code);

    List<AdaptiveFilingSchedule> list();
}
