package com.acme.finance.credit.collateral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps tiered collateral targets by code. */
public interface TieredCollateralTargetStore {
    Optional<TieredCollateralTarget> find(String code);

    void save(TieredCollateralTarget item);

    boolean remove(String code);

    List<TieredCollateralTarget> list();
}
