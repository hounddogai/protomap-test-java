package com.acme.finance.closeops.elimination.variance;

import java.util.List;
import java.util.Optional;

/** Keeps weighted elimination variances by code. */
public interface WeightedEliminationVarianceStore {
    Optional<WeightedEliminationVariance> find(String code);

    void save(WeightedEliminationVariance item);

    boolean remove(String code);

    List<WeightedEliminationVariance> list();
}
