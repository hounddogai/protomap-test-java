package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;
import java.util.Optional;

/** Keeps legacy plan version rollups by code. */
public interface LegacyPlanVersionRollupStore {
    Optional<LegacyPlanVersionRollup> find(String code);

    void save(LegacyPlanVersionRollup item);

    boolean remove(String code);

    List<LegacyPlanVersionRollup> list();
}
