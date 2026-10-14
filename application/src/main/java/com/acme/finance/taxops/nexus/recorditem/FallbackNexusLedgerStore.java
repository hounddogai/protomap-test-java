package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps fallback nexus ledgers by code. */
public interface FallbackNexusLedgerStore {
    Optional<FallbackNexusLedger> find(String code);

    void save(FallbackNexusLedger item);

    boolean remove(String code);

    List<FallbackNexusLedger> list();
}
