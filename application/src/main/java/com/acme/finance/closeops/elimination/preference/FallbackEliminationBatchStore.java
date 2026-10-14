package com.acme.finance.closeops.elimination.preference;

import java.util.List;
import java.util.Optional;

/** Keeps fallback elimination batches by code. */
public interface FallbackEliminationBatchStore {
    Optional<FallbackEliminationBatch> find(String code);

    void save(FallbackEliminationBatch item);

    boolean remove(String code);

    List<FallbackEliminationBatch> list();
}
