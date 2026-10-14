package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot cycles by code. */
public interface TaxLotCycleStore {
    Optional<TaxLotCycle> find(String code);

    void save(TaxLotCycle item);

    boolean remove(String code);

    List<TaxLotCycle> list();
}
