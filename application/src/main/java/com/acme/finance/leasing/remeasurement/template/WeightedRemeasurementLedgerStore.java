package com.acme.finance.leasing.remeasurement.template;

import java.util.List;
import java.util.Optional;

/** Keeps weighted remeasurement ledgers by code. */
public interface WeightedRemeasurementLedgerStore {
    Optional<WeightedRemeasurementLedger> find(String code);

    void save(WeightedRemeasurementLedger item);

    boolean remove(String code);

    List<WeightedRemeasurementLedger> list();
}
