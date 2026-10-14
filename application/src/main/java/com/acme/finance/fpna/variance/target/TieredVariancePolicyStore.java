package com.acme.finance.fpna.variance.target;

import java.util.List;
import java.util.Optional;

/** Keeps tiered variance policies by code. */
public interface TieredVariancePolicyStore {
    Optional<TieredVariancePolicy> find(String code);

    void save(TieredVariancePolicy item);

    boolean remove(String code);

    List<TieredVariancePolicy> list();
}
