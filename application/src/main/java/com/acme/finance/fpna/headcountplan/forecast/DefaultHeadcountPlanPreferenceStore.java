package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps default headcount plan preferences by code. */
public interface DefaultHeadcountPlanPreferenceStore {
    Optional<DefaultHeadcountPlanPreference> find(String code);

    void save(DefaultHeadcountPlanPreference item);

    boolean remove(String code);

    List<DefaultHeadcountPlanPreference> list();
}
