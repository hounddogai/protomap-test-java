package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps rolling headcount plan overrides by code. */
public interface RollingHeadcountPlanOverrideStore {
    Optional<RollingHeadcountPlanOverride> find(String code);

    void save(RollingHeadcountPlanOverride item);

    boolean remove(String code);

    List<RollingHeadcountPlanOverride> list();
}
