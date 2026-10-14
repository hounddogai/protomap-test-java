package com.acme.finance.investor.capitalcall.metric;

import java.util.List;
import java.util.Optional;

/** Keeps pending capital call overrides by code. */
public interface PendingCapitalCallOverrideStore {
    Optional<PendingCapitalCallOverride> find(String code);

    void save(PendingCapitalCallOverride item);

    boolean remove(String code);

    List<PendingCapitalCallOverride> list();
}
