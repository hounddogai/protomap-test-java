package com.acme.finance.credit.collateral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps collateral targets by code. */
public interface CollateralTargetStore {
    Optional<CollateralTarget> find(String code);

    void save(CollateralTarget item);

    boolean remove(String code);

    List<CollateralTarget> list();
}
