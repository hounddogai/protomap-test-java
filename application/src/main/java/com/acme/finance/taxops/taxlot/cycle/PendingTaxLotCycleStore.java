package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps pending tax lot cycles by code. */
public interface PendingTaxLotCycleStore {
    Optional<PendingTaxLotCycle> find(String code);

    void save(PendingTaxLotCycle item);

    boolean remove(String code);

    List<PendingTaxLotCycle> list();
}
