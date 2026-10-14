package com.acme.finance.credit.collateral.digest;

import java.util.List;
import java.util.Optional;

/** Keeps collateral profiles by code. */
public interface CollateralProfileStore {
    Optional<CollateralProfile> find(String code);

    void save(CollateralProfile item);

    boolean remove(String code);

    List<CollateralProfile> list();
}
