package com.acme.finance.credit.rating.audit;

import java.util.List;
import java.util.Optional;

/** Keeps rating checkpoints by code. */
public interface RatingCheckpointStore {
    Optional<RatingCheckpoint> find(String code);

    void save(RatingCheckpoint item);

    boolean remove(String code);

    List<RatingCheckpoint> list();
}
