package com.acme.finance.closeops.elimination.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps elimination batches by code. */
public interface EliminationBatchStore {
    Optional<EliminationBatch> find(String code);

    void save(EliminationBatch item);

    boolean remove(String code);

    List<EliminationBatch> list();
}
