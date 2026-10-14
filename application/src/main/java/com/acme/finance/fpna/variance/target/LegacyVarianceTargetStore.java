package com.acme.finance.fpna.variance.target;

import java.util.List;
import java.util.Optional;

/** Keeps legacy variance targets by code. */
public interface LegacyVarianceTargetStore {
    Optional<LegacyVarianceTarget> find(String code);

    void save(LegacyVarianceTarget item);

    boolean remove(String code);

    List<LegacyVarianceTarget> list();
}
