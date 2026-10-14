package com.acme.finance.fpna.driver.variance;

import java.util.List;
import java.util.Optional;

/** Keeps global driver ledgers by code. */
public interface GlobalDriverLedgerStore {
    Optional<GlobalDriverLedger> find(String code);

    void save(GlobalDriverLedger item);

    boolean remove(String code);

    List<GlobalDriverLedger> list();
}
