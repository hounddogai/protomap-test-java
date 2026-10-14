package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps capital call overrides by code. */
public interface CapitalCallOverrideStore {
    Optional<CapitalCallOverride> find(String code);

    void save(CapitalCallOverride item);

    boolean remove(String code);

    List<CapitalCallOverride> list();
}
