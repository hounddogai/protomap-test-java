package com.acme.finance.fpna.variance.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps variance cycles by code. */
public interface VarianceCycleStore {
    Optional<VarianceCycle> find(String code);

    void save(VarianceCycle item);

    boolean remove(String code);

    List<VarianceCycle> list();
}
