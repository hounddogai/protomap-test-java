package com.acme.finance.investor.nav.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps global nav batches by code. */
public interface GlobalNavBatchStore {
    Optional<GlobalNavBatch> find(String code);

    void save(GlobalNavBatch item);

    boolean remove(String code);

    List<GlobalNavBatch> list();
}
