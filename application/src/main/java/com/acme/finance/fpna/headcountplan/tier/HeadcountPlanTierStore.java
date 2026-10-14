package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan tiers by code. */
public interface HeadcountPlanTierStore {
    Optional<HeadcountPlanTier> find(String code);

    void save(HeadcountPlanTier item);

    boolean remove(String code);

    List<HeadcountPlanTier> list();
}
