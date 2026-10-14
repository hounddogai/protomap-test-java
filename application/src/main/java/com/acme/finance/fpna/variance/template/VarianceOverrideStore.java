package com.acme.finance.fpna.variance.template;

import java.util.List;
import java.util.Optional;

/** Keeps variance overrides by code. */
public interface VarianceOverrideStore {
    Optional<VarianceOverride> find(String code);

    void save(VarianceOverride item);

    boolean remove(String code);

    List<VarianceOverride> list();
}
