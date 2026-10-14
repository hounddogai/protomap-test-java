package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;
import java.util.Optional;

/** Keeps capped tax return checkpoints by code. */
public interface CappedTaxReturnCheckpointStore {
    Optional<CappedTaxReturnCheckpoint> find(String code);

    void save(CappedTaxReturnCheckpoint item);

    boolean remove(String code);

    List<CappedTaxReturnCheckpoint> list();
}
