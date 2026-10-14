package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement digests by code. */
public interface RemeasurementDigestStore {
    Optional<RemeasurementDigest> find(String code);

    void save(RemeasurementDigest item);

    boolean remove(String code);

    List<RemeasurementDigest> list();
}
