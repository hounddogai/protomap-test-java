package com.acme.finance.fpna.driver.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps driver ledgers by code. */
public interface DriverLedgerStore {
    Optional<DriverLedger> find(String code);

    void save(DriverLedger item);

    boolean remove(String code);

    List<DriverLedger> list();
}
