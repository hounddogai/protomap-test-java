package com.acme.finance.credit.collateral.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal collateral cycles by code. */
public interface SeasonalCollateralCycleStore {
    Optional<SeasonalCollateralCycle> find(String code);

    void save(SeasonalCollateralCycle item);

    boolean remove(String code);

    List<SeasonalCollateralCycle> list();
}
