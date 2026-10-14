package com.acme.finance.fpna.variance.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps variance profiles by code. */
public interface VarianceProfileStore {
    Optional<VarianceProfile> find(String code);

    void save(VarianceProfile item);

    boolean remove(String code);

    List<VarianceProfile> list();
}
