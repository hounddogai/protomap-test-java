package com.acme.finance.fpna.headcountplan.target;

import java.util.List;
import java.util.Optional;

/** Keeps regional headcount plan tiers by code. */
public interface RegionalHeadcountPlanTierStore {
    Optional<RegionalHeadcountPlanTier> find(String code);

    void save(RegionalHeadcountPlanTier item);

    boolean remove(String code);

    List<RegionalHeadcountPlanTier> list();
}
