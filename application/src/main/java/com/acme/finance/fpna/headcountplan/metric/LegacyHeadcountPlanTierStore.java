package com.acme.finance.fpna.headcountplan.metric;

import java.util.List;
import java.util.Optional;

/** Keeps legacy headcount plan tiers by code. */
public interface LegacyHeadcountPlanTierStore {
    Optional<LegacyHeadcountPlanTier> find(String code);

    void save(LegacyHeadcountPlanTier item);

    boolean remove(String code);

    List<LegacyHeadcountPlanTier> list();
}
