package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps pending headcount plan overrides by code. */
public interface PendingHeadcountPlanOverrideStore {
    Optional<PendingHeadcountPlanOverride> find(String code);

    void save(PendingHeadcountPlanOverride item);

    boolean remove(String code);

    List<PendingHeadcountPlanOverride> list();
}
