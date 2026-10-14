package com.acme.finance.credit.collateral.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps collateral metrics by code. */
public interface CollateralMetricStore {
    Optional<CollateralMetric> find(String code);

    void save(CollateralMetric item);

    boolean remove(String code);

    List<CollateralMetric> list();
}
