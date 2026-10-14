package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps batched collateral baselines by code. */
public interface BatchedCollateralBaselineStore {
    Optional<BatchedCollateralBaseline> find(String code);

    void save(BatchedCollateralBaseline item);

    boolean remove(String code);

    List<BatchedCollateralBaseline> list();
}
