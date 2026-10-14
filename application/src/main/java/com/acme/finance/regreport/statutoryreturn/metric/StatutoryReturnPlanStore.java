package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return plans by code. */
public interface StatutoryReturnPlanStore {
    Optional<StatutoryReturnPlan> find(String code);

    void save(StatutoryReturnPlan item);

    boolean remove(String code);

    List<StatutoryReturnPlan> list();
}
