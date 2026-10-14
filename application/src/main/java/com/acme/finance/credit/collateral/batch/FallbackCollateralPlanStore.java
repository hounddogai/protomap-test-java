package com.acme.finance.credit.collateral.batch;

import java.util.List;
import java.util.Optional;

/** Keeps fallback collateral plans by code. */
public interface FallbackCollateralPlanStore {
    Optional<FallbackCollateralPlan> find(String code);

    void save(FallbackCollateralPlan item);

    boolean remove(String code);

    List<FallbackCollateralPlan> list();
}
