package com.acme.finance.credit.collateral.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps collateral rollups by code. */
public interface CollateralRollupStore {
    Optional<CollateralRollup> find(String code);

    void save(CollateralRollup item);

    boolean remove(String code);

    List<CollateralRollup> list();
}
