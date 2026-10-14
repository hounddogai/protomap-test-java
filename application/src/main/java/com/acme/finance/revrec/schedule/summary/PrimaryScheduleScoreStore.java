package com.acme.finance.revrec.schedule.summary;

import java.util.List;
import java.util.Optional;

/** Keeps primary schedule scores by code. */
public interface PrimaryScheduleScoreStore {
    Optional<PrimaryScheduleScore> find(String code);

    void save(PrimaryScheduleScore item);

    boolean remove(String code);

    List<PrimaryScheduleScore> list();
}
