package com.acme.finance.fpna.planversion.request;

import java.util.List;
import java.util.Optional;

/** Keeps plan version requests by code. */
public interface PlanVersionRequestStore {
    Optional<PlanVersionRequest> find(String code);

    void save(PlanVersionRequest item);

    boolean remove(String code);

    List<PlanVersionRequest> list();
}
