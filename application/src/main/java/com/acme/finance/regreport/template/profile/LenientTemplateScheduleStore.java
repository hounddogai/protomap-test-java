package com.acme.finance.regreport.template.profile;

import java.util.List;
import java.util.Optional;

/** Keeps lenient template schedules by code. */
public interface LenientTemplateScheduleStore {
    Optional<LenientTemplateSchedule> find(String code);

    void save(LenientTemplateSchedule item);

    boolean remove(String code);

    List<LenientTemplateSchedule> list();
}
