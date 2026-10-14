package com.acme.finance.fpna.variance.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps variance adjustments by code. */
public interface VarianceAdjustmentStore {
    Optional<VarianceAdjustment> find(String code);

    void save(VarianceAdjustment item);

    boolean remove(String code);

    List<VarianceAdjustment> list();
}
