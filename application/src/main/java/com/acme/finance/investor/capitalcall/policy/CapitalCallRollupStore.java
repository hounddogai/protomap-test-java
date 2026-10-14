package com.acme.finance.investor.capitalcall.policy;

import java.util.List;
import java.util.Optional;

/** Keeps capital call rollups by code. */
public interface CapitalCallRollupStore {
    Optional<CapitalCallRollup> find(String code);

    void save(CapitalCallRollup item);

    boolean remove(String code);

    List<CapitalCallRollup> list();
}
