package com.acme.finance.credit.collateral.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps primary collateral metrics by code. */
public interface PrimaryCollateralMetricStore {
    Optional<PrimaryCollateralMetric> find(String code);

    void save(PrimaryCollateralMetric item);

    boolean remove(String code);

    List<PrimaryCollateralMetric> list();
}
