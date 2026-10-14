package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;
import java.util.Optional;

/** Keeps plan version estimates by code. */
public interface PlanVersionEstimateStore {
    Optional<PlanVersionEstimate> find(String code);

    void save(PlanVersionEstimate item);

    boolean remove(String code);

    List<PlanVersionEstimate> list();
}
