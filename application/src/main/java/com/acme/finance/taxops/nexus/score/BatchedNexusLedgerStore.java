package com.acme.finance.taxops.nexus.score;

import java.util.List;
import java.util.Optional;

/** Keeps batched nexus ledgers by code. */
public interface BatchedNexusLedgerStore {
    Optional<BatchedNexusLedger> find(String code);

    void save(BatchedNexusLedger item);

    boolean remove(String code);

    List<BatchedNexusLedger> list();
}
