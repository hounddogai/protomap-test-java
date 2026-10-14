package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;
import java.util.Optional;

/** Keeps primary statutory return batches by code. */
public interface PrimaryStatutoryReturnBatchStore {
    Optional<PrimaryStatutoryReturnBatch> find(String code);

    void save(PrimaryStatutoryReturnBatch item);

    boolean remove(String code);

    List<PrimaryStatutoryReturnBatch> list();
}
