package com.acme.finance.fpna.variance.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps variance targets by code. */
public interface VarianceTargetStore {
    Optional<VarianceTarget> find(String code);

    void save(VarianceTarget item);

    boolean remove(String code);

    List<VarianceTarget> list();
}
