package com.acme.finance.revrec.schedule.segment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy schedule targets by code. */
public interface LegacyScheduleTargetStore {
    Optional<LegacyScheduleTarget> find(String code);

    void save(LegacyScheduleTarget item);

    boolean remove(String code);

    List<LegacyScheduleTarget> list();
}
