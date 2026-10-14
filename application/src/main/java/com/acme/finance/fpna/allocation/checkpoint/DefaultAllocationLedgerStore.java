package com.acme.finance.fpna.allocation.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps default allocation ledgers by code. */
public interface DefaultAllocationLedgerStore {
    Optional<DefaultAllocationLedger> find(String code);

    void save(DefaultAllocationLedger item);

    boolean remove(String code);

    List<DefaultAllocationLedger> list();
}
