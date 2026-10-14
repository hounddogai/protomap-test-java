package com.acme.finance.credit.collateral.target;

import java.util.List;
import java.util.Optional;

/** Keeps collateral batches by code. */
public interface CollateralBatchStore {
    Optional<CollateralBatch> find(String code);

    void save(CollateralBatch item);

    boolean remove(String code);

    List<CollateralBatch> list();
}
