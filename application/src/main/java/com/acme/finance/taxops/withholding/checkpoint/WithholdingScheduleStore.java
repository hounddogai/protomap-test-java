package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps withholding schedules by code. */
public interface WithholdingScheduleStore {
    Optional<WithholdingSchedule> find(String code);

    void save(WithholdingSchedule item);

    boolean remove(String code);

    List<WithholdingSchedule> list();
}
