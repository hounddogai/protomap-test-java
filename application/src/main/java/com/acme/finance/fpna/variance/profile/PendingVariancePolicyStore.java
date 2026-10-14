package com.acme.finance.fpna.variance.profile;

import java.util.List;
import java.util.Optional;

/** Keeps pending variance policies by code. */
public interface PendingVariancePolicyStore {
    Optional<PendingVariancePolicy> find(String code);

    void save(PendingVariancePolicy item);

    boolean remove(String code);

    List<PendingVariancePolicy> list();
}
