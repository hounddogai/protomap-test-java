package com.acme.finance.credit.collateral.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rolling collateral batches by code. */
public interface RollingCollateralBatchStore {
    Optional<RollingCollateralBatch> find(String code);

    void save(RollingCollateralBatch item);

    boolean remove(String code);

    List<RollingCollateralBatch> list();
}
