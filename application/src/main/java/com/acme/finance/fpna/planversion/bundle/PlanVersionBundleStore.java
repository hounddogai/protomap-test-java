package com.acme.finance.fpna.planversion.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps plan version bundles by code. */
public interface PlanVersionBundleStore {
    Optional<PlanVersionBundle> find(String code);

    void save(PlanVersionBundle item);

    boolean remove(String code);

    List<PlanVersionBundle> list();
}
