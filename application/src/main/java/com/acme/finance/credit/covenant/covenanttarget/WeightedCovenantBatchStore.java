package com.acme.finance.credit.covenant.covenanttarget;

import java.util.List;
import java.util.Optional;

/** Keeps weighted covenant batches by code. */
public interface WeightedCovenantBatchStore {
    Optional<WeightedCovenantBatch> find(String code);

    void save(WeightedCovenantBatch item);

    boolean remove(String code);

    List<WeightedCovenantBatch> list();
}
