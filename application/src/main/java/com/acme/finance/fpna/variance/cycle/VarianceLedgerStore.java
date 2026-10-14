package com.acme.finance.fpna.variance.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps variance ledgers by code. */
public interface VarianceLedgerStore {
    Optional<VarianceLedger> find(String code);

    void save(VarianceLedger item);

    boolean remove(String code);

    List<VarianceLedger> list();
}
