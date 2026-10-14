package com.acme.finance.fpna.planversion.preference;

import java.util.List;
import java.util.Optional;

/** Keeps global plan version preferences by code. */
public interface GlobalPlanVersionPreferenceStore {
    Optional<GlobalPlanVersionPreference> find(String code);

    void save(GlobalPlanVersionPreference item);

    boolean remove(String code);

    List<GlobalPlanVersionPreference> list();
}
