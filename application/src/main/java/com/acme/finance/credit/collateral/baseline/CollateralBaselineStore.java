package com.acme.finance.credit.collateral.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps collateral baselines by code. */
public interface CollateralBaselineStore {
    Optional<CollateralBaseline> find(String code);

    void save(CollateralBaseline item);

    boolean remove(String code);

    List<CollateralBaseline> list();
}
