package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps weighted statutory return cycles by code. */
public interface WeightedStatutoryReturnCycleStore {
    Optional<WeightedStatutoryReturnCycle> find(String code);

    void save(WeightedStatutoryReturnCycle item);

    boolean remove(String code);

    List<WeightedStatutoryReturnCycle> list();
}
