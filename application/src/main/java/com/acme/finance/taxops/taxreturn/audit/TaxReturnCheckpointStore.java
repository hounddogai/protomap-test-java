package com.acme.finance.taxops.taxreturn.audit;

import java.util.List;
import java.util.Optional;

/** Keeps tax return checkpoints by code. */
public interface TaxReturnCheckpointStore {
    Optional<TaxReturnCheckpoint> find(String code);

    void save(TaxReturnCheckpoint item);

    boolean remove(String code);

    List<TaxReturnCheckpoint> list();
}
