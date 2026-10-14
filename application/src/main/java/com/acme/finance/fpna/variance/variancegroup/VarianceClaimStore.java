package com.acme.finance.fpna.variance.variancegroup;

import java.util.List;
import java.util.Optional;

/** Keeps variance claims by code. */
public interface VarianceClaimStore {
    Optional<VarianceClaim> find(String code);

    void save(VarianceClaim item);

    boolean remove(String code);

    List<VarianceClaim> list();
}
