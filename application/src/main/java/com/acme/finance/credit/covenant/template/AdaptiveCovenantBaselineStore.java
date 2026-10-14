package com.acme.finance.credit.covenant.template;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive covenant baselines by code. */
public interface AdaptiveCovenantBaselineStore {
    Optional<AdaptiveCovenantBaseline> find(String code);

    void save(AdaptiveCovenantBaseline item);

    boolean remove(String code);

    List<AdaptiveCovenantBaseline> list();
}
