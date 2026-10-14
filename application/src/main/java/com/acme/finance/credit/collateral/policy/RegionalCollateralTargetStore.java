package com.acme.finance.credit.collateral.policy;

import java.util.List;
import java.util.Optional;

/** Keeps regional collateral targets by code. */
public interface RegionalCollateralTargetStore {
    Optional<RegionalCollateralTarget> find(String code);

    void save(RegionalCollateralTarget item);

    boolean remove(String code);

    List<RegionalCollateralTarget> list();
}
