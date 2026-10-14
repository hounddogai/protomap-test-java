package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach estimates by code. */
public interface LimitBreachEstimateStore {
    Optional<LimitBreachEstimate> find(String code);

    void save(LimitBreachEstimate item);

    boolean remove(String code);

    List<LimitBreachEstimate> list();
}
