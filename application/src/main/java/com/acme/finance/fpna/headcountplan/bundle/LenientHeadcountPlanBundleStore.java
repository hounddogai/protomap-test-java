package com.acme.finance.fpna.headcountplan.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps lenient headcount plan bundles by code. */
public interface LenientHeadcountPlanBundleStore {
    Optional<LenientHeadcountPlanBundle> find(String code);

    void save(LenientHeadcountPlanBundle item);

    boolean remove(String code);

    List<LenientHeadcountPlanBundle> list();
}
