package com.acme.finance.taxops.nexus.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps fallback nexus schedules by code. */
public interface FallbackNexusScheduleStore {
    Optional<FallbackNexusSchedule> find(String code);

    void save(FallbackNexusSchedule item);

    boolean remove(String code);

    List<FallbackNexusSchedule> list();
}
