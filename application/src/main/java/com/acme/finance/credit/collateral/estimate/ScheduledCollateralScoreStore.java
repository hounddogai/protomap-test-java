package com.acme.finance.credit.collateral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled collateral scores by code. */
public interface ScheduledCollateralScoreStore {
    Optional<ScheduledCollateralScore> find(String code);

    void save(ScheduledCollateralScore item);

    boolean remove(String code);

    List<ScheduledCollateralScore> list();
}
