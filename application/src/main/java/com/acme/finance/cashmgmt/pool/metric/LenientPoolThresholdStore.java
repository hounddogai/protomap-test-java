package com.acme.finance.cashmgmt.pool.metric;

import java.util.List;
import java.util.Optional;

/** Keeps lenient pool thresholds by code. */
public interface LenientPoolThresholdStore {
    Optional<LenientPoolThreshold> find(String code);

    void save(LenientPoolThreshold item);

    boolean remove(String code);

    List<LenientPoolThreshold> list();
}
