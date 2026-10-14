package com.acme.finance.fpna.driver.plan;

import java.util.List;
import java.util.Optional;

/** Keeps strict driver plans by code. */
public interface StrictDriverPlanStore {
    Optional<StrictDriverPlan> find(String code);

    void save(StrictDriverPlan item);

    boolean remove(String code);

    List<StrictDriverPlan> list();
}
