package com.acme.finance.fpna.headcountplan.template;

import java.util.List;
import java.util.Optional;

/** Keeps lenient headcount plan overrides by code. */
public interface LenientHeadcountPlanOverrideStore {
    Optional<LenientHeadcountPlanOverride> find(String code);

    void save(LenientHeadcountPlanOverride item);

    boolean remove(String code);

    List<LenientHeadcountPlanOverride> list();
}
