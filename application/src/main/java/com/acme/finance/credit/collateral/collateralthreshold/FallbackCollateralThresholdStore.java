package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps fallback collateral thresholds by code. */
public interface FallbackCollateralThresholdStore {
    Optional<FallbackCollateralThreshold> find(String code);

    void save(FallbackCollateralThreshold item);

    boolean remove(String code);

    List<FallbackCollateralThreshold> list();
}
