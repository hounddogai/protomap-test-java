package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan overrides by code. */
public interface HeadcountPlanOverrideStore {
    Optional<HeadcountPlanOverride> find(String code);

    void save(HeadcountPlanOverride item);

    boolean remove(String code);

    List<HeadcountPlanOverride> list();
}
