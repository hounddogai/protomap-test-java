package com.acme.finance.fpna.planversion.request;

import java.util.List;
import java.util.Optional;

/** Keeps plan version scores by code. */
public interface PlanVersionScoreStore {
    Optional<PlanVersionScore> find(String code);

    void save(PlanVersionScore item);

    boolean remove(String code);

    List<PlanVersionScore> list();
}
