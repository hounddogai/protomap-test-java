package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;
import java.util.Optional;

/** Keeps global plan version thresholds by code. */
public interface GlobalPlanVersionThresholdStore {
    Optional<GlobalPlanVersionThreshold> find(String code);

    void save(GlobalPlanVersionThreshold item);

    boolean remove(String code);

    List<GlobalPlanVersionThreshold> list();
}
