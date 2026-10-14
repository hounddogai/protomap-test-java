package com.acme.finance.taxops.nexus.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled nexus ledgers by code. */
public interface ScheduledNexusLedgerStore {
    Optional<ScheduledNexusLedger> find(String code);

    void save(ScheduledNexusLedger item);

    boolean remove(String code);

    List<ScheduledNexusLedger> list();
}
