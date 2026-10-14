package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps fallback sweep ledgers by code. */
public interface FallbackSweepLedgerStore {
    Optional<FallbackSweepLedger> find(String code);

    void save(FallbackSweepLedger item);

    boolean remove(String code);

    List<FallbackSweepLedger> list();
}
