package com.acme.finance.taxops.nexus.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps nexus ledgers by code. */
public interface NexusLedgerStore {
    Optional<NexusLedger> find(String code);

    void save(NexusLedger item);

    boolean remove(String code);

    List<NexusLedger> list();
}
