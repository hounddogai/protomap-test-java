package com.acme.finance.fpna.allocation.notice;

import java.util.List;
import java.util.Optional;

/** Keeps allocation ledgers by code. */
public interface AllocationLedgerStore {
    Optional<AllocationLedger> find(String code);

    void save(AllocationLedger item);

    boolean remove(String code);

    List<AllocationLedger> list();
}
