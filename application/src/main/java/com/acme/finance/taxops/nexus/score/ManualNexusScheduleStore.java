package com.acme.finance.taxops.nexus.score;

import java.util.List;
import java.util.Optional;

/** Keeps manual nexus schedules by code. */
public interface ManualNexusScheduleStore {
    Optional<ManualNexusSchedule> find(String code);

    void save(ManualNexusSchedule item);

    boolean remove(String code);

    List<ManualNexusSchedule> list();
}
