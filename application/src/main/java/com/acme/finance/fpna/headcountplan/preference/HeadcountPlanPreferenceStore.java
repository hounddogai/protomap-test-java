package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan preferences by code. */
public interface HeadcountPlanPreferenceStore {
    Optional<HeadcountPlanPreference> find(String code);

    void save(HeadcountPlanPreference item);

    boolean remove(String code);

    List<HeadcountPlanPreference> list();
}
