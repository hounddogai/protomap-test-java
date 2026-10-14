package com.acme.finance.fpna.variance.variancemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps variance schedules by code. */
public interface VarianceScheduleStore {
    Optional<VarianceSchedule> find(String code);

    void save(VarianceSchedule item);

    boolean remove(String code);

    List<VarianceSchedule> list();
}
