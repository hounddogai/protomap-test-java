package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;
import java.util.Optional;

/** Keeps lenient limit breach estimates by code. */
public interface LenientLimitBreachEstimateStore {
    Optional<LenientLimitBreachEstimate> find(String code);

    void save(LenientLimitBreachEstimate item);

    boolean remove(String code);

    List<LenientLimitBreachEstimate> list();
}
