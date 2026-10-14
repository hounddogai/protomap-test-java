package com.acme.finance.fpna.variance.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps variance policies by code. */
public interface VariancePolicyStore {
    Optional<VariancePolicy> find(String code);

    void save(VariancePolicy item);

    boolean remove(String code);

    List<VariancePolicy> list();
}
