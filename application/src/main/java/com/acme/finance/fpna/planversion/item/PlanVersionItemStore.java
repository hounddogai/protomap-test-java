package com.acme.finance.fpna.planversion.item;

import java.util.List;
import java.util.Optional;

/** Keeps plan version items by code. */
public interface PlanVersionItemStore {
    Optional<PlanVersionItem> find(String code);

    void save(PlanVersionItem item);

    boolean remove(String code);

    List<PlanVersionItem> list();
}
