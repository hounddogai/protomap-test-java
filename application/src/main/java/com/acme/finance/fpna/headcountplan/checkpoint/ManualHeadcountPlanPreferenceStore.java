package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps manual headcount plan preferences by code. */
public interface ManualHeadcountPlanPreferenceStore {
    Optional<ManualHeadcountPlanPreference> find(String code);

    void save(ManualHeadcountPlanPreference item);

    boolean remove(String code);

    List<ManualHeadcountPlanPreference> list();
}
