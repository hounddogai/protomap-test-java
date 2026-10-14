package com.acme.finance.credit.collateral.digest;

import java.util.List;
import java.util.Optional;

/** Keeps collateral entries by code. */
public interface CollateralEntryStore {
    Optional<CollateralEntry> find(String code);

    void save(CollateralEntry item);

    boolean remove(String code);

    List<CollateralEntry> list();
}
