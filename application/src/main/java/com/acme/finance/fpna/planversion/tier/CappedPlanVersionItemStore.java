package com.acme.finance.fpna.planversion.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capped plan version items by code. */
public interface CappedPlanVersionItemStore {
    Optional<CappedPlanVersionItem> find(String code);

    void save(CappedPlanVersionItem item);

    boolean remove(String code);

    List<CappedPlanVersionItem> list();
}
