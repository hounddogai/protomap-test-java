package com.acme.finance.leasing.renewal.tier;

import java.util.List;
import java.util.Optional;

/** Keeps renewal batches by code. */
public interface RenewalBatchStore {
    Optional<RenewalBatch> find(String code);

    void save(RenewalBatch item);

    boolean remove(String code);

    List<RenewalBatch> list();
}
