package com.acme.finance.closeops.accrual.score;

import java.util.List;
import java.util.Optional;

/** Keeps weighted accrual scores by code. */
public interface WeightedAccrualScoreStore {
    Optional<WeightedAccrualScore> find(String code);

    void save(WeightedAccrualScore item);

    boolean remove(String code);

    List<WeightedAccrualScore> list();
}
