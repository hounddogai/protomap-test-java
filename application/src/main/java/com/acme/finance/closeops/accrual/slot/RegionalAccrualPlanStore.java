package com.acme.finance.closeops.accrual.slot;

import java.util.List;
import java.util.Optional;

/** Keeps regional accrual plans by code. */
public interface RegionalAccrualPlanStore {
    Optional<RegionalAccrualPlan> find(String code);

    void save(RegionalAccrualPlan item);

    boolean remove(String code);

    List<RegionalAccrualPlan> list();
}
