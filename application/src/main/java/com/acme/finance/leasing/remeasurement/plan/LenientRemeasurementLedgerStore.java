package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;
import java.util.Optional;

/** Keeps lenient remeasurement ledgers by code. */
public interface LenientRemeasurementLedgerStore {
    Optional<LenientRemeasurementLedger> find(String code);

    void save(LenientRemeasurementLedger item);

    boolean remove(String code);

    List<LenientRemeasurementLedger> list();
}
