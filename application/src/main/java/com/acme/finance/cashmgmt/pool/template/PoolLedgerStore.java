package com.acme.finance.cashmgmt.pool.template;

import java.util.List;
import java.util.Optional;

/** Keeps pool ledgers by code. */
public interface PoolLedgerStore {
    Optional<PoolLedger> find(String code);

    void save(PoolLedger item);

    boolean remove(String code);

    List<PoolLedger> list();
}
