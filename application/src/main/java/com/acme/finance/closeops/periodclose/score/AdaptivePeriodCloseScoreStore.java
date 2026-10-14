package com.acme.finance.closeops.periodclose.score;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive period close scores by code. */
public interface AdaptivePeriodCloseScoreStore {
    Optional<AdaptivePeriodCloseScore> find(String code);

    void save(AdaptivePeriodCloseScore item);

    boolean remove(String code);

    List<AdaptivePeriodCloseScore> list();
}
