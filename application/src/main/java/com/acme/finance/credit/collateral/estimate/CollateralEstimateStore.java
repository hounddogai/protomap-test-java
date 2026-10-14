package com.acme.finance.credit.collateral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps collateral estimates by code. */
public interface CollateralEstimateStore {
    Optional<CollateralEstimate> find(String code);

    void save(CollateralEstimate item);

    boolean remove(String code);

    List<CollateralEstimate> list();
}
