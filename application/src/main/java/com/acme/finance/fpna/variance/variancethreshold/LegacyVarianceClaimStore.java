package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps legacy variance claims by code. */
public interface LegacyVarianceClaimStore {
    Optional<LegacyVarianceClaim> find(String code);

    void save(LegacyVarianceClaim item);

    boolean remove(String code);

    List<LegacyVarianceClaim> list();
}
