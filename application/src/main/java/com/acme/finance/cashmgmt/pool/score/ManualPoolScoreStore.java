package com.acme.finance.cashmgmt.pool.score;

import java.util.List;
import java.util.Optional;

/** Keeps manual pool scores by code. */
public interface ManualPoolScoreStore {
    Optional<ManualPoolScore> find(String code);

    void save(ManualPoolScore item);

    boolean remove(String code);

    List<ManualPoolScore> list();
}
