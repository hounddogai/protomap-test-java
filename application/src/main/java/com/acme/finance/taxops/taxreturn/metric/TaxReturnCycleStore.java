package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps tax return cycles by code. */
public interface TaxReturnCycleStore {
    Optional<TaxReturnCycle> find(String code);

    void save(TaxReturnCycle item);

    boolean remove(String code);

    List<TaxReturnCycle> list();
}
