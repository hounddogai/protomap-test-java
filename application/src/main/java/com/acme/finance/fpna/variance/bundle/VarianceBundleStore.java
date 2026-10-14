package com.acme.finance.fpna.variance.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps variance bundles by code. */
public interface VarianceBundleStore {
    Optional<VarianceBundle> find(String code);

    void save(VarianceBundle item);

    boolean remove(String code);

    List<VarianceBundle> list();
}
