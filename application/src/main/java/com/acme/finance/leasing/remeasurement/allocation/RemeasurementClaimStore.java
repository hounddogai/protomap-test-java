package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement claims by code. */
public interface RemeasurementClaimStore {
    Optional<RemeasurementClaim> find(String code);

    void save(RemeasurementClaim item);

    boolean remove(String code);

    List<RemeasurementClaim> list();
}
