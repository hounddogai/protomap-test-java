package com.acme.finance.regreport.validation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive validation schedules by code. */
public interface AdaptiveValidationScheduleStore {
    Optional<AdaptiveValidationSchedule> find(String code);

    void save(AdaptiveValidationSchedule item);

    boolean remove(String code);

    List<AdaptiveValidationSchedule> list();
}
