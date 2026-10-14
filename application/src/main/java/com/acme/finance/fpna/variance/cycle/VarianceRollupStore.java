package com.acme.finance.fpna.variance.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps variance rollups by code. */
public interface VarianceRollupStore {
    Optional<VarianceRollup> find(String code);

    void save(VarianceRollup item);

    boolean remove(String code);

    List<VarianceRollup> list();
}
