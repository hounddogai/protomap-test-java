package com.acme.finance.taxops.nexus.metric;

import java.util.List;
import java.util.Optional;

/** Keeps lenient nexus metrics by code. */
public interface LenientNexusMetricStore {
    Optional<LenientNexusMetric> find(String code);

    void save(LenientNexusMetric item);

    boolean remove(String code);

    List<LenientNexusMetric> list();
}
