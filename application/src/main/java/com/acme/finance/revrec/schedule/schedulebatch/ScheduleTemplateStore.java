package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps schedule templates by code. */
public interface ScheduleTemplateStore {
    Optional<ScheduleTemplate> find(String code);

    void save(ScheduleTemplate item);

    boolean remove(String code);

    List<ScheduleTemplate> list();
}
