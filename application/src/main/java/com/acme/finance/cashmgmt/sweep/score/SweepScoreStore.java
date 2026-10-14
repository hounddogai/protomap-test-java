package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;
import java.util.Optional;

/** Keeps sweep scores by code. */
public interface SweepScoreStore {
    Optional<SweepScore> find(String code);

    void save(SweepScore item);

    boolean remove(String code);

    List<SweepScore> list();
}
