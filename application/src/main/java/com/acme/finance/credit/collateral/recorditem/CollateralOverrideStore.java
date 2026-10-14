package com.acme.finance.credit.collateral.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps collateral overrides by code. */
public interface CollateralOverrideStore {
    Optional<CollateralOverride> find(String code);

    void save(CollateralOverride item);

    boolean remove(String code);

    List<CollateralOverride> list();
}
