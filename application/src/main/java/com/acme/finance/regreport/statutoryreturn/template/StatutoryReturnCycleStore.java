package com.acme.finance.regreport.statutoryreturn.template;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return cycles by code. */
public interface StatutoryReturnCycleStore {
    Optional<StatutoryReturnCycle> find(String code);

    void save(StatutoryReturnCycle item);

    boolean remove(String code);

    List<StatutoryReturnCycle> list();
}
