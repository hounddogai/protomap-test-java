package com.acme.finance.fpna.driver.rule;

import java.util.List;
import java.util.Optional;

/** Keeps strict driver ledgers by code. */
public interface StrictDriverLedgerStore {
    Optional<StrictDriverLedger> find(String code);

    void save(StrictDriverLedger item);

    boolean remove(String code);

    List<StrictDriverLedger> list();
}
