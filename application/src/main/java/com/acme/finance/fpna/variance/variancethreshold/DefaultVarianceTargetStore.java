package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps default variance targets by code. */
public interface DefaultVarianceTargetStore {
    Optional<DefaultVarianceTarget> find(String code);

    void save(DefaultVarianceTarget item);

    boolean remove(String code);

    List<DefaultVarianceTarget> list();
}
