package com.acme.finance.leasing.lease.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps lease ledgers by code. */
public interface LeaseLedgerStore {
    Optional<LeaseLedger> find(String code);

    void save(LeaseLedger item);

    boolean remove(String code);

    List<LeaseLedger> list();
}
