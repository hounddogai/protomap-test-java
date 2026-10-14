package com.acme.finance.fpna.variance.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal variance cycles by code. */
public interface SeasonalVarianceCycleStore {
    Optional<SeasonalVarianceCycle> find(String code);

    void save(SeasonalVarianceCycle item);

    boolean remove(String code);

    List<SeasonalVarianceCycle> list();
}
