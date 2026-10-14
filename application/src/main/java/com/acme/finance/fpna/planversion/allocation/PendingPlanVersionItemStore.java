package com.acme.finance.fpna.planversion.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps pending plan version items by code. */
public interface PendingPlanVersionItemStore {
    Optional<PendingPlanVersionItem> find(String code);

    void save(PendingPlanVersionItem item);

    boolean remove(String code);

    List<PendingPlanVersionItem> list();
}
