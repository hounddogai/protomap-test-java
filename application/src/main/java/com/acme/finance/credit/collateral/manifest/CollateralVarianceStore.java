package com.acme.finance.credit.collateral.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps collateral variances by code. */
public interface CollateralVarianceStore {
    Optional<CollateralVariance> find(String code);

    void save(CollateralVariance item);

    boolean remove(String code);

    List<CollateralVariance> list();
}
