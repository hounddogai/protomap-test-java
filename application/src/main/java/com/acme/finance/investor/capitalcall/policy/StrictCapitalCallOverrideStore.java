package com.acme.finance.investor.capitalcall.policy;

import java.util.List;
import java.util.Optional;

/** Keeps strict capital call overrides by code. */
public interface StrictCapitalCallOverrideStore {
    Optional<StrictCapitalCallOverride> find(String code);

    void save(StrictCapitalCallOverride item);

    boolean remove(String code);

    List<StrictCapitalCallOverride> list();
}
