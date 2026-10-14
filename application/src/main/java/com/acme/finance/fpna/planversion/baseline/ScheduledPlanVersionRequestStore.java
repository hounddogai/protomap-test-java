package com.acme.finance.fpna.planversion.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled plan version requests by code. */
public interface ScheduledPlanVersionRequestStore {
    Optional<ScheduledPlanVersionRequest> find(String code);

    void save(ScheduledPlanVersionRequest item);

    boolean remove(String code);

    List<ScheduledPlanVersionRequest> list();
}
