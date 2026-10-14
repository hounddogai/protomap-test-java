package com.acme.finance.credit.collateral.target;

import java.util.List;
import java.util.Optional;

/** Keeps primary collateral targets by code. */
public interface PrimaryCollateralTargetStore {
    Optional<PrimaryCollateralTarget> find(String code);

    void save(PrimaryCollateralTarget item);

    boolean remove(String code);

    List<PrimaryCollateralTarget> list();
}
