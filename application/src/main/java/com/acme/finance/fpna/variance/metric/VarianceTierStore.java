package com.acme.finance.fpna.variance.metric;

import java.util.List;
import java.util.Optional;

/** Keeps variance tiers by code. */
public interface VarianceTierStore {
    Optional<VarianceTier> find(String code);

    void save(VarianceTier item);

    boolean remove(String code);

    List<VarianceTier> list();
}
