package com.acme.finance.cashmgmt.pool.score;

import java.util.List;
import java.util.Optional;

/** Keeps regional pool ledgers by code. */
public interface RegionalPoolLedgerStore {
    Optional<RegionalPoolLedger> find(String code);

    void save(RegionalPoolLedger item);

    boolean remove(String code);

    List<RegionalPoolLedger> list();
}
