package com.acme.finance.investor.capitalcall.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capital call mappings by code. */
public interface CapitalCallMappingStore {
    Optional<CapitalCallMapping> find(String code);

    void save(CapitalCallMapping item);

    boolean remove(String code);

    List<CapitalCallMapping> list();
}
