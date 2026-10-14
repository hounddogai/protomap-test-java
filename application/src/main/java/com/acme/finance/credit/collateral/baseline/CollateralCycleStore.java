package com.acme.finance.credit.collateral.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps collateral cycles by code. */
public interface CollateralCycleStore {
    Optional<CollateralCycle> find(String code);

    void save(CollateralCycle item);

    boolean remove(String code);

    List<CollateralCycle> list();
}
