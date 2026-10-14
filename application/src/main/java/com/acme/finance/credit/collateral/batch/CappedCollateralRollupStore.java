package com.acme.finance.credit.collateral.batch;

import java.util.List;
import java.util.Optional;

/** Keeps capped collateral rollups by code. */
public interface CappedCollateralRollupStore {
    Optional<CappedCollateralRollup> find(String code);

    void save(CappedCollateralRollup item);

    boolean remove(String code);

    List<CappedCollateralRollup> list();
}
