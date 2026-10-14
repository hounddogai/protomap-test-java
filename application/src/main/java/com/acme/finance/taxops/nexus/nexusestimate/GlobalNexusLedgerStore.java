package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.List;
import java.util.Optional;

/** Keeps global nexus ledgers by code. */
public interface GlobalNexusLedgerStore {
    Optional<GlobalNexusLedger> find(String code);

    void save(GlobalNexusLedger item);

    boolean remove(String code);

    List<GlobalNexusLedger> list();
}
