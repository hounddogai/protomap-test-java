package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;
import java.util.Optional;

/** Keeps regional collateral cycles by code. */
public interface RegionalCollateralCycleStore {
    Optional<RegionalCollateralCycle> find(String code);

    void save(RegionalCollateralCycle item);

    boolean remove(String code);

    List<RegionalCollateralCycle> list();
}
