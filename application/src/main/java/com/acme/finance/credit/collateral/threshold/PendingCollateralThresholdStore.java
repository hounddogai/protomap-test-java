package com.acme.finance.credit.collateral.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps pending collateral thresholds by code. */
public interface PendingCollateralThresholdStore {
    Optional<PendingCollateralThreshold> find(String code);

    void save(PendingCollateralThreshold item);

    boolean remove(String code);

    List<PendingCollateralThreshold> list();
}
