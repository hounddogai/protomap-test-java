package com.acme.finance.credit.covenant.notice;

import java.util.List;
import java.util.Optional;

/** Keeps covenant batches by code. */
public interface CovenantBatchStore {
    Optional<CovenantBatch> find(String code);

    void save(CovenantBatch item);

    boolean remove(String code);

    List<CovenantBatch> list();
}
