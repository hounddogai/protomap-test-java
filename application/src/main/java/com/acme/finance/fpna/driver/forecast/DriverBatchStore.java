package com.acme.finance.fpna.driver.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps driver batches by code. */
public interface DriverBatchStore {
    Optional<DriverBatch> find(String code);

    void save(DriverBatch item);

    boolean remove(String code);

    List<DriverBatch> list();
}
