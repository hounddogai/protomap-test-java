package com.acme.finance.leasing.lease.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps lease batches by code. */
public interface LeaseBatchStore {
    Optional<LeaseBatch> find(String code);

    void save(LeaseBatch item);

    boolean remove(String code);

    List<LeaseBatch> list();
}
