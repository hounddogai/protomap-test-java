package com.acme.finance.credit.limitbreach.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps strict limit breach estimates by code. */
public interface StrictLimitBreachEstimateStore {
    Optional<StrictLimitBreachEstimate> find(String code);

    void save(StrictLimitBreachEstimate item);

    boolean remove(String code);

    List<StrictLimitBreachEstimate> list();
}
