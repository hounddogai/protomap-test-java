package com.acme.finance.credit.collateral.target;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal collateral scores by code. */
public interface SeasonalCollateralScoreStore {
    Optional<SeasonalCollateralScore> find(String code);

    void save(SeasonalCollateralScore item);

    boolean remove(String code);

    List<SeasonalCollateralScore> list();
}
