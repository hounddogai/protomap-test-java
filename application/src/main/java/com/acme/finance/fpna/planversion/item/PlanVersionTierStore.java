package com.acme.finance.fpna.planversion.item;

import java.util.List;
import java.util.Optional;

/** Keeps plan version tiers by code. */
public interface PlanVersionTierStore {
    Optional<PlanVersionTier> find(String code);

    void save(PlanVersionTier item);

    boolean remove(String code);

    List<PlanVersionTier> list();
}
