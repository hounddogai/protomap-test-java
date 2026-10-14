package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps fallback remeasurement digests by code. */
public interface FallbackRemeasurementDigestStore {
    Optional<FallbackRemeasurementDigest> find(String code);

    void save(FallbackRemeasurementDigest item);

    boolean remove(String code);

    List<FallbackRemeasurementDigest> list();
}
