package com.acme.finance.closeops.elimination.claim;

import java.util.List;
import java.util.Optional;

/** Keeps default elimination variances by code. */
public interface DefaultEliminationVarianceStore {
    Optional<DefaultEliminationVariance> find(String code);

    void save(DefaultEliminationVariance item);

    boolean remove(String code);

    List<DefaultEliminationVariance> list();
}
